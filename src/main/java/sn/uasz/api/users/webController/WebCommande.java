package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.client.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.api.users.utils.CreateopenCSV;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.security.Principal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Slf4j
@Controller
public class  WebCommande {
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private UfrService ufrService;


    @GetMapping("/export-to-csv")
    public void exportIntoCSV(HttpServletResponse response,Principal principal) throws Exception {
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
        String currentDateTime = dateFormatter.format(new Date());
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=expression_de_besoins_Dept_Informatique__" + currentDateTime + ".csv");
        List<Commande> list = ClientCommande.getCommandeByDepartement(userEmail.getDepartement().getNom());
        CreateopenCSV.writeDateToCsvUsingArray(response.getWriter(), list);

    }
    @GetMapping("/responsableMatiere/export-to-csv")
    public void exportIntoCSVOrdersConfirm(HttpServletResponse response,String nomDepartement, Integer ufrId) throws Exception {
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
        String currentDateTime = dateFormatter.format(new Date());
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=expression_de_besoins_Dept_Informatique__" + currentDateTime + ".csv");

        if (nomDepartement != null) {
            List<Commande> commandeList = ClientCommande.getCommandeByDepartement(nomDepartement);
            if (commandeList.size() > 0) {
                List<Commande> commandes = new ArrayList<>();
                for (Commande commande :commandeList) {
                    if (commande.getStatus().getNom().equals("confirmer")) {
                        commandes.add(commande);
                    }
                }
                CreateopenCSV.writeDateToCsvUsingArray(response.getWriter(), commandes);
            }
        } else if (ufrId != null) {
            List<Commande> commandeList = ClientCommande.getAllOrdersByUfr(ufrId);
            if (commandeList.size() > 0) {
                List<Commande> commandes = new ArrayList<>();
                for (Commande commande : ClientCommande.getAllOrdersByUfr(ufrId)) {
                    if (commande.getStatus().getNom().equals("confirmer")) {
                        commandes.add(commande);
                    }
                }
                CreateopenCSV.writeDateToCsvUsingArray(response.getWriter(), commandes);
            }
        }else {
            List<Commande> list = ClientCommande.getCommandes();
            List<Commande> commandeList = new ArrayList<>();
            for (Commande commande : list){
                if (commande.getStatus().getNom().equals("confirmer")){
                    commandeList.add(commande);
                }
            }
            CreateopenCSV.writeDateToCsvUsingArray(response.getWriter(), commandeList);
        }

    }
    @RequestMapping("/chefDepartement/list-budget")
    public String budget(Model model,Principal principal, String nomStatus) throws Exception {
        if(principal == null){
            return "redirect:/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        //model.addAttribute("commandes", ClientCommande.getCommandes());
        model.addAttribute("nomChefDepartement", userEmail.getPrenom());

        return "/chefDepartement/list-budget";
    }
    @RequestMapping("/chefDepartement/list-orders")
    public String orders(Model model,Principal principal, String nomStatus) throws Exception {
        if(principal == null){
            return "redirect:/connecter";
         }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomChefDepartement", userEmail.getPrenom());
        if (nomStatus != null) {
            List<Commande> commandes = new ArrayList<>();
            for (Commande c : ClientCommande.getCommandeByDepartement(userEmail.getDepartement().getNom())) {
                if (c.getStatus().getNom().equals(nomStatus)) {
                    commandes.add(c);
                }
            }
            model.addAttribute("commandes", commandes);
            model.addAttribute("statusList", ClientCommande.getAllStatus());
        } else {
            model.addAttribute("commandes", ClientCommande.getCommandeByDepartement(userEmail.getDepartement().getNom()));
            model.addAttribute("statusList", ClientCommande.getAllStatus());
        }

        return "/chefDepartement/list-orders";
    }
    @RequestMapping("/chefDepartement/list-orders-specifique")
    public String ordersSpecifiqueList(Model model,Principal principal, String nomStatus) throws Exception {
        if(principal == null){
            return "redirect:/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomChefDepartement", userEmail.getPrenom());
        if (nomStatus != null) {
            List<Commande> commandes = new ArrayList<>();
            for (Commande c : ClientCommande.getCommandeByDepartement(userEmail.getDepartement().getNom())) {
                if (c.getStatus().getNom().equals(nomStatus)) {
                    commandes.add(c);
                }
            }
            model.addAttribute("commandes", commandes);
            model.addAttribute("statusList", ClientCommande.getAllStatus());
        } else {
            model.addAttribute("commandes", ClientCommande.getCommandeByDepartement(userEmail.getDepartement().getNom()));
            model.addAttribute("statusList", ClientCommande.getAllStatus());
        }

        return "/chefDepartement/list-orders-specifique";
    }
    @RequestMapping("/chefDepartement/orders-detail/{id}")
    public String commandeByUserEmail(Model model,Principal principal,@PathVariable(name = "id") Integer id) throws Exception {
        if(principal == null){
            return "redirect:/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomChefDepartement", userEmail.getPrenom());
        Commande commande = ClientCommande.getCommandeById(id);
        model.addAttribute("statusId", ClientCommande.getAllStatus());
        model.addAttribute("commandeId", commande);

       model.addAttribute("user", userService.findByEmail(commande.getUserEmail()));
        List<Product> product = new ArrayList<>();
        List<Categorie> categories = new ArrayList<>();
        for (Ligne ligne : commande.panier.lignes) {
            Product product1 = ClientProduct.getProductbyid(ligne.getProd());
            if (product.size() == 0) {
                product.add(product1);
                categories.add(product1.getCategorie());
            } else {
                if (!product.contains(product1)) {
                    product.add(product1);
                    if(!categories.contains(product1.getCategorie())) {
                        categories.add(ClientCategorie.getCategorieById(Math.toIntExact(product1.getCategorie().getId())));
                    }
                }
            }
        }
        model.addAttribute("produit", product);
        model.addAttribute("categorie", categories);
        return "/chefDepartement/orders-detail";

    }

    @GetMapping("/passerCommande")
    public String passerCommande(HttpServletRequest request, Model model, Principal principal) throws Exception {
        if(principal == null){
         return "redirect:/connecter";
        }
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        String username = principal.getName();

        UserDto user = userService.findByEmail(username);
        Panier cart =  ClientPanier.getCartBySession(sessionToken);

        Commande commande = new Commande();
        commande.setUserEmail(user.getEmail());
        commande.setPanier(cart);
        commande.setDepartement(user.getDepartement().getNom());
        commande.setUfrId(user.getUfr().getId());

        ClientCommande.passerCommande(commande);
        cart.setSessionToken(null);
        ClientPanier.modifierPanier(cart);

        sessionToken = null;
        request.getSession().setAttribute("sessiontToken", sessionToken);

        return "redirect:/commande";
    }
    @GetMapping("/commandeSpecifique")
    public String passerCommandeSpecifique(HttpServletRequest request, Model model, Principal principal) throws Exception {
        if(principal == null){
            return "redirect:/connecter";
        }
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        String username = principal.getName();

        UserDto user = userService.findByEmail(username);
        Panier cart =  ClientPanier.getCartBySession(sessionToken);

        Commande commande = new Commande();
        commande.setUserEmail(user.getEmail());
        commande.setPanier(cart);
        commande.setDepartement(user.getDepartement().getNom());
        commande.setUfrId(user.getUfr().getId());
        commande.setSpecifique("specifique");
        ClientCommande.passerCommande(commande);
        cart.setSessionToken(null);
        ClientPanier.modifierPanier(cart);

        sessionToken = null;
        request.getSession().setAttribute("sessiontToken", sessionToken);

        return "redirect:/commande";
    }
    @GetMapping("/commande")
    public String commandeId(HttpServletRequest request, Model model, Principal principal) throws Exception {

        if(principal == null) {
            return "redirect:/connecter";
        }
        String username = principal.getName();
        UserDto user = userService.findByEmail(username);
        model.addAttribute("userLogin", user.getPrenom());

        List<Commande> commande = ClientCommande.getCommandeByUser(user.getEmail());
        model.addAttribute("commandeId",commande);

        List<Product> product = new ArrayList<>();

        for (Commande commande1 : commande){
            for (Ligne ligne : commande1.getPanier().getLignes()){
                if (product.size() == 0){
                    product.add(ClientProduct.getProductbyid(ligne.getProd()));

                } else {
                    Product product1 =  ClientProduct.getProductbyid(ligne.getProd());
                    if (!product.contains(product1)){
                        product.add(product1);
                       }
                }

            }
        }

        model.addAttribute("statusId",ClientCommande.getAllStatus());
        model.addAttribute("produit", product);

        return "/commande";
    }

    @PostMapping("/editOrder")
    public String editOrder(@ModelAttribute Commande commande) throws Exception {
        ClientCommande.modifierCommande(commande);
        return "redirect:/chefDepartement/list-orders";
    }
    @GetMapping("/chefDepartement/update-orders/{id}")
    @ResponseBody
    public Commande updateOrder(@PathVariable("id") Integer id, Model model, Principal principal) throws Exception {
        return ClientCommande.getCommandeById(id);

    }
    @PostMapping("/editLigne")
    public String editLigne(@ModelAttribute Ligne ligne, HttpServletRequest request, Model model) throws Exception {
        Product prix = ClientProduct.getProductbyid(ligne.getProd());
        double prixModifier = prix.getPrixUnitaire();
        ligne.setTotal(prixModifier*ligne.getQuantite());

        ClientLigne.modifierLigne(ligne);
        model.addAttribute("message" , " modifier avec succes");
        return "redirect:" + request.getHeader("Referer");

    }
    @GetMapping("/chefDepartement/update-ligne/{idLigne}")
    @ResponseBody
    public Ligne updateLigne(@PathVariable("idLigne") Integer idLigne, Model model, Principal principal) throws Exception {
        return  ClientLigne.getLignebyid(idLigne);

    }

    @GetMapping("/chefDepartement/delete-ligne/{id}")
    public String deleteLigne(@PathVariable("id") int id,Principal principal) throws Exception {

       if(principal == null){
            return "redirect:/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        ClientLigne.deleteLignebyid(id, userEmail.getDepartement().getNom());
        return "redirect:/chefDepartement/list-orders";
    }

    @GetMapping("/chefDepartement/delete-commande/{id}")
    public String supprimerCommande(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientCommande.supprimerCommande(id);
        return "redirect:/chefDepartement/list-orders";
    }

//******************************************************************************************************************
@GetMapping("/responsableMatiere/list-orders")
public String order(Model model,Principal principal,String nomDepartement, Integer ufrId) throws Exception {
    if (principal == null){
        return "/connecter";
    }
    String username = principal.getName();
    UserDto userEmail = userService.findByEmail(username);
    model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());
    model.addAttribute("statusList", ClientCommande.getAllStatus());

    if (nomDepartement != null) {
        List<Commande> commandes = new ArrayList<>();
        for (Commande commande : ClientCommande.getCommandeByDepartement(nomDepartement)) {
            if (commande.getStatus().getNom().equals("confirmer")) {
                //c.getStatus().setNom("en cours");
                commandes.add(commande);
            }
        }
        model.addAttribute("commandes", commandes);
        model.addAttribute("listDepartement", departementService.getAllDepartement());
        model.addAttribute("listUfr", ufrService.getAllUfr());
    } else if (ufrId != null) {
        List<Commande> commandes = new ArrayList<>();
        for (Commande commande : ClientCommande.getAllOrdersByUfr(ufrId)) {
            if (commande.getStatus().getNom().equals("confirmer")) {
                //c.getStatus().setNom("en cours");
                commandes.add(commande);
            }
        }
        model.addAttribute("commandes", commandes);
        model.addAttribute("listDepartement", departementService.getAllDepartement());
        model.addAttribute("listUfr", ufrService.getAllUfr());
    } else {
        List<Commande> commandes = new ArrayList<>();
        for (Commande commande : ClientCommande.getCommandes()) {
            if (commande.getStatus().getNom().equals("confirmer")) {
                //c.getStatus().setNom("en cours");
                commandes.add(commande);
            }
        }
        model.addAttribute("commandes", commandes);
        model.addAttribute("listDepartement", departementService.getAllDepartement());
        model.addAttribute("listUfr", ufrService.getAllUfr());
    }
    return "/responsableMatiere/list-orders";

}
    /*@RequestMapping("/responsableMatiere/{nomDepart}")
    public String orderByDepart(@PathVariable("nomDepart") String nomDepart, Model model,Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        List<Commande> commandes = new ArrayList<>();
        for (Commande c : ClientCommande.getCommandeByDepartement(nomDepart)) {
            if (c.getStatus().getNom().equals("confirmer")) {
                c.getStatus().setNom("en cours");
                commandes.add(c);
            }
        }
        model.addAttribute("commandesDepartement", commandes);

        return "/responsableMatiere/list-ordersByDepartement";

    }

     */
    @RequestMapping("/responsableMatiere/orders-detail/{id}")
    public String commandeByUserEmai(Model model,Principal principal,@PathVariable(name = "id") Integer id) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        Commande commande = ClientCommande.getCommandeById(id);
        model.addAttribute("statusId", ClientCommande.getAllStatus());
        model.addAttribute("commandeId", commande);
        model.addAttribute("user", userService.findByEmail(commande.getUserEmail()));

        List<Product> product = new ArrayList<>();
        List<Categorie> categories = new ArrayList<>();
        for (Ligne ligne : commande.panier.lignes) {
            Product product1 = ClientProduct.getProductbyid(ligne.getProd());
            if (product.size() == 0) {
                product.add(product1);
                categories.add(product1.getCategorie());
            } else {
                if (!product.contains(product1)) {
                    product.add(product1);
                    if(!categories.contains(product1.getCategorie())) {
                        categories.add(ClientCategorie.getCategorieById(Math.toIntExact(product1.getCategorie().getId())));
                    }
                }
            }
        }
        model.addAttribute("produit", product);
        model.addAttribute("categorie", categories);
        return "/responsableMatiere/orders-detail";

    }


    @PostMapping("/editOrdeByRes")
    public String editOrdeByRes(@ModelAttribute Commande commande) throws Exception {
        ClientCommande.modifierCommande(commande);
        return "redirect:/responsableMatiere/list-orders";
    }
    @GetMapping("/responsableMatiere/update-orders/{id}")
    @ResponseBody
    public Commande updateOrde(@PathVariable("id") Integer id, Model model, Principal principal) throws Exception {
       return  ClientCommande.getCommandeById(id);
    }
    @PostMapping("/editLign")
    public String editLign(@ModelAttribute Ligne ligne, HttpServletRequest request, Model model) throws Exception {
        ClientLigne.modifierLigne(ligne);
        model.addAttribute("message" , "status modifier avec succes");
        return "redirect:" + request.getHeader("Referer");
    }
    @GetMapping("/responsableMatiere/update-ligne/{idLigne}")
    @ResponseBody
    public Ligne updateLign(@PathVariable("idLigne") Integer idLigne, Model model) throws Exception {
        return ClientLigne.getLignebyid(idLigne);
    }

    @GetMapping("/responsableMatiere/delete-commande/{id}")
    public String supprimerComm(@PathVariable(name = "id") int id, Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        ClientCommande.supprimerCommande(id);
        return "redirect:/responsableMatiere/list-orders";
    }

    @GetMapping("/responsableMatiere/list-cartNoValide")
    public String listCcartNoValide(Model model,Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        model.addAttribute("paniers", ClientPanier.getPanierNonValide());

        return "/responsableMatiere/list-cartNoValide";

    }
    @GetMapping("/responsableMatiere/{sessionToken}")
    public String supprimerPanierId(@PathVariable("sessionToken") String sessionToken) throws Exception {
        ClientPanier.supprimerPanier(sessionToken);
        return "redirect:/responsableMatiere/list-cartNoValide";
    }



}
