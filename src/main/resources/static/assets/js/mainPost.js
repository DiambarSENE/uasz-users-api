(function($){
  var $form = $('#roleInfo');
  $form.on('submit', function(e) {
    e.preventDefault();
     var nom =$("#nom").val();
        if(nom == ""){
           $("#lblNom").html("Entrez le nom");
        }else{
            $.ajax({
              url: $form.attr('action'),
              type: 'post',
              data: $form.serialize(),
                  success: function(response) {
                      alert("Role ajouter avec succes");
                      $("#addModal").modal('hide' );
                      location.reload();
              },
              error: function (e) {
                            alert("Role existe deja");
                             $("#addModal").modal('hide' );
                             location.reload();
                          }
          });
  }
})
}(jQuery));

(function($){
  var $form = $('#ufrInfo');
  $form.on('submit', function(e) {
    e.preventDefault();
    var nom =$("#nomAdd").val();
    if(nom == ""){
       $("#lblNom").html("Entrez le nom");
    }else{
        $.ajax({
              url: $form.attr('action'),
              type: 'post',
              data: $form.serialize(),
              success: function(response) {
                  alert("Ufr ajouter avec succes");
                  $("#addModalUfr").modal('hide');
                  location.reload();
              },
              error: function (e) {
                    alert("Ufr existe deja");
                     $("#addModalUfr").modal('hide' );
                     location.reload();
                  }
          });
    }
})
}(jQuery));

(function($){
  var $form = $('#departementInfo');
  $form.on('submit', function(e) {
    e.preventDefault();
     var nom =$("#nomAdd").val();
        if(nom == ""){
           $("#lblNom").html("Entrez le nom");
        }else{
            $.ajax({
              url: $form.attr('action'),
              type: 'post',
              data: $form.serialize(),
                  success: function(response) {
                      alert("Departement ajouter avec succes");
                      $("#addModal").modal('hide' );
                      location.reload();
              },
              error: function (e) {
                            alert("Departement existe deja");
                             $("#addModal").modal('hide');
                             location.reload();
                          }
          });
  }
})
}(jQuery));


(function($){
  var $form = $('#statusInfo');
  $form.on('submit', function(e) {
    e.preventDefault();
     var nom =$("#nomAdd").val();
        if(nom == ""){
           $("#lblNom").html("Entrez le nom");
        }else{
            $.ajax({
              url: $form.attr('action'),
              type: 'post',
              data: $form.serialize(),
                  success: function(response) {
                      alert("Status ajouter avec succes");
                      $("#addModal").modal('hide');
                      location.reload();
              },
              error: function (e) {
                            alert("Status existe deja");
                             $("#addModal").modal('hide');
                             location.reload();
                          }
          });
  }
})
}(jQuery));

(function($){
  var $form = $('#userInfo');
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
                  alert("User ajouter avec succes");
                  $("#addModal").modal('hide');
                  location.reload();
          },
          error: function (e) {
                        alert("User existe deja");
                         $("#addModal").modal('hide');
                         location.reload();
                      }
      });
  }
})
}(jQuery));

(function($){
  var $form = $('#userInfoUpdate');
  $form.on('submit', function(e) {
    e.preventDefault();
    $.ajax({
      url: $form.attr('action'),
      type: 'post',
      data: $form.serialize(),
      success: function(response) {
              alert("User modifier avec succes");
              $("#editModalUser").modal('hide');
              location.reload();
      },
      error: function (e) {
                    alert("Impossible de modifier");
                     $("#editModalUser").modal('hide');
                     location.reload();
                  }
  });
})
}(jQuery));
/*
(function($){
  var $form = $('#produitInfo');
  $form.on('submit', function(e) {
    e.preventDefault();

    var nom =$("#nom").val();
    var prixUnitaire =$("#prixUnitaire").val();
    var reference =$("#reference").val();
    var uniteStock =$("#uniteStock").val();
    var libele =$("#libele").val();
    var nbreArticleUniteStock =$("#nbreArticleUniteStock").val();
    var prixUniteStock =$("#prixUniteStock").val();


    if(nom == ""){
       $("#lblNom").html("Entrez le nom");
    }else if(libele == ""){
       $("#lblLibele").html("Entrez le libele");
   }else if(uniteStock == ""){
       $("#lblUniteStock").html("Entrez le uniteStock");
    }else if(nbreArticleUniteStock == ""){
       $("#lblNbreArticleUniteStock").html("Entrez le Nbre Article Unite Stock");
    }else if(prixUniteStock == ""){
       $("#lblPrixUniteStock").html("Entrez le prixUniteStock");
    }else if(prixUnitaire == ""){
       $("#lblPrixUnitaire").html("Entrez le prix Unitaire");
    }else if(reference == ""){
       $("#lblReference").html("Entrez la reference");
    }else{
        $.ajax({
          url: $form.attr('action'),
          type: 'post',
          data: $form.serialize(),
          success: function(response) {
                  alert("Produit  ajouter avec succes");
                  $("#addModalProd").modal('hide');
                  location.reload();
          },
          error: function (e) {
                        alert("Produit existe deja");
                         $("#addModalProd").modal('hide');
                         location.reload();
          }
      });
    }
})
}(jQuery));
*/
/*
(function($){
    var $form = $('#formCate');
    $form.submit(function(e) {
    e.preventDefault();
    nom =$("#nom").val();
    if(nom == ""){
       $("#lblNom").html("Entrez le nom");
    }else{
            $.ajax({
              url: '/addCategory',
              type: 'post',
              data: $form.serialize(),
              success: function(response) {
                   alert("Categorie  ajouter avec succes");
                   $("#addModalCat").modal('hide');
                   location.reload();
              },
              error: function (e) {
                   alert("categorie existe deja");
                   $("#addModalCat").modal('hide');
                   location.reload();
              }
          });
  }
})
}(jQuery));
*/
