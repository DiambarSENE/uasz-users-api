/*(function($){
  var $form = $('#myform');
  $form.on('submit', function(e) {
    e.preventDefault();
    $.ajax({
      url: $form.attr('action'),
      type: 'post',
      data: $form.serialize(),
      success: function(response) {

        // if the response contains any errors, replace the form
       // if ($(response).find('.has-error').length) {
          //$form.replaceWith(response);
        //} else {
          // in this case we can actually replace the form
          // with the response as well, unless we want to
          // show the success message a different way
       // }
      }
  });
});
}(jQuery));*/

/*
 $(document).ready(function() {
 function getAll() {
      	$.ajax({
            type: 'GET',
            url: '/sessionPanier',
            success: function(response) {

            }
        });
     }
 });
 */

(function($){
  var $form = $('#inscriptionUser');
  $form.on('submit', function(e) {
    e.preventDefault();
    var nom =$("#nom").val();
    var prenom =$("#prenom").val();
    var matricule =$("#matricule").val();
    var telephone =$("#telephone").val();
    var email =$("#email").val();
    var password =$("#password").val();
    var repeatPassword =$("#repeatPassword").val();
    var role =$("#role").val();

    if(nom == ""){
       $("#lblNom").html("Entrez le nom");
    }else if(prenom == ""){
        $("#lblPrenom").html("Entrez le prenom");
    }else if(matricule == ""){
        $("#lblMatricule").html("Entrez le matricule");
    }else if(telephone == ""){
        $("#lblTelephone").html("Entrez le numero de telephone");
    }else if(email == ""){
        $("#lblEmail").html("Entrez l'adresse email");
    }else if(password == ""){
        $("#lblPasse").html("Entrez le mot de passe");
    }else if(repeatPassword == ""){
        $("#lblPasseRepeate").html("Entrez le mot de passe");
    }else if(role == ""){
        $("#lblRole").html("Selectionnez le role");
    }else {
        $.ajax({
          url: $form.attr('action'),
          type: 'post',
          data: $form.serialize(),
          success: function(response) {
                alert("Inscription reussie vous pouvez continuer");
                $("#login").modal('hide');
                location.reload();
        },
          error: function (e) {
                alert("Erreur verifier les donnees saisies");
                $("#login").modal('hide');
                location.reload();

        }
      });
  }
})
}(jQuery));
