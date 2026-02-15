$(document).ready(function(){
   //suppression
    $('.deleteButon').on('click', function(event){
         event.preventDefault();
        var href = $(this).attr('href');
        $('#deleteModa #deleteId').attr('href',href)
        $('#deleteModa').modal();
    });
//fonction de modification du budget
    $('.updateButonBudget').on('click', function(event){
        event.preventDefault();
        var href = $(this).attr('href');
        $.get(href, function(budget, status){
            $('#idEdit').val(budget.id);
            $('#budgetMaterielEdit').val(budget.budgetMateriel);
            $('#budgetMaterielSpecifiqueEdit').val(budget.budgetMaterielSpecifique);
           $('#nombreDePersonneEdit').val(budget.nombreDePersonne);
        })
         $('#updateModalBudget').modal();
    });
    $('.findButonBudget').on('click', function(event){
            event.preventDefault();
            var href = $(this).attr('href');
            $.get(href, function(budget, status){
                $('#idFind').text(budget.id);
                $('#budgetMaterielFind').text(budget.budgetMateriel);
                $('#budgetMaterielSpecifiqueFind').text(budget.budgetMaterielSpecifique);
                $('#nombreDePersonneFind').text(budget.nombreDePersonne);
                $('#sommePourChaquePersonneFind').text(budget.sommePourChaquePersonne);
                $('#dateCreationFind').text(budget.dateCreation);
                $('#activeFind').text(budget.active);
                $('#userIdFind').text(budget.userId);
            })
             $('#findModalBudget').modal();
        });
//fonction de modification
    $('.updateButon').on('click', function(event){
        event.preventDefault();
        var href = $(this).attr('href');
        $.get(href, function(role, status){
            $('#idEdit').val(role.id);
            $('#nomEdit').val(role.nom);
            $('#descriptionEdit').val(role.description);
        })
         $('#updateModal').modal();
    });

    //fonction de modification role
        $('.findButon').on('click', function(event){
            event.preventDefault();
            console.log('working 3');
            var href = $(this).attr('href');
            $.get(href, function(role, status){
                $('#idFind').val(role.id);
                $('#nomFind').val(role.nom);
                $('#userIdFind').val(role.userId);
                $('#dateCreationFind').val(role.dateCreation.substr(0,10));
                $('#descriptionFind').val(role.description);
            })
             $('#findModal').modal();
        });
    //fonction de modification user
            $('.editUser').on('click', function(event){
                event.preventDefault();
                var href = $(this).attr('href');
                $.get(href, function(user, status){
                    $('#idFind').val(user.id);
                    $('#nomFind').val(user.nom);
                    $('#prenomFind').val(user.prenom);
                    $('#telephoneFind').val(user.telephone);
                    $('#emailFind').val(user.email);
                    $('#matriculeFind').val(user.matricule);
                    $('#passwordFind').val(user.password);
                    $('#ufrFind').text(user.ufr.nom);
                    $('#departementFind').text(user.departement.nom);
                    $('#rolesFind').val(user.roles.nom);
                })
                 $('#editModalUser').modal();
            });

//fonction de modification
    $('.ligneButon').on('click', function(event){
        event.preventDefault();
        var href = $(this).attr('href');
        $.get(href, function(ligne, status){
            $('#idEdit').val(ligne.id);
            $('#prodEdit').val(ligne.prod);
            $('#totalEdit').val(ligne.total);
            $('#quantiteEdit').val(ligne.quantite);
            $('#statusEdit').val(ligne.status);
        })
         $('#ligneModal').modal();
    });


//fonction de modification de status commande
    $('.updateButonCom').on('click', function(event){
        event.preventDefault();
        var href = $(this).attr('href');
        $.get(href, function(commande, status){
            $('#idEdit').val(commande.id);
            $('#nomDepartement').val(commande.departement);
            $('#nomDateCreation').val(commande.dateCreation);
            $('#nomEmail').val(commande.userEmail);
            $('#nomPanier').val(commande.panier.id);
            $('#nomStatus').val(commande.status.nom);
        })
         $('#updateModalCom').modal();
    });
    //fonction de modification de categorie
        $('.updateButonCat').on('click', function(event){
            event.preventDefault();
            var href = $(this).attr('href');
            $.get(href, function(categorie, status){
                $('#idCat').val(categorie.id);
                $('#nomCat').val(categorie.nom);
                $('#imagesCa').val(categorie.images);
                $('#archiveCat').val(categorie.archive);
                var images_div = "<img id=\"rowImg\" src=\"./assets/images/categorie/"+categorie.images+"\">";

                 $('.imagesCat').append(images_div);
            })
             $('#updateModalCat').modal();

        });

        $(".DeleteRow").on("click", function () {
                    $('#rowImg').remove();
                });

    //fonction de modification de produit
            $('.updateButonProd').on('click', function(event){
                event.preventDefault();
                var href = $(this).attr('href');
                $.get(href, function(produit, status){
                    $('#idEdit').val(produit.id);
                    $('#nomEdit').val(produit.nom);
                    $('#referenceEdit').val(produit.reference);
                    $('#libeleEdit').val(produit.libele);
                    $('#descriptionEdit').val(produit.description);
                    $('#categorieEdit').text(produit.categorie.nom);
                    $('#codeBarreEdit').val(produit.codeBarre);
                    $('#prixDeRevientEdit').val(produit.prixDeRevient);
                    $('#prixUnitaireEdit').val(produit.prixUnitaire);
                    $('#uniteDetailEdit').val(produit.uniteDetail);
                    $('#uniteStockEdit').val(produit.uniteStock);
                    $('#nbreArticleUniteStockEdit').val(produit.nbreArticleUniteStock);
                    $('#prixUniteStockEdit').val(produit.prixUniteStock);
                    $('#imagesEdit').val(produit.images);
                    $('#dateCreationEdit').val(produit.dateCreation);
                    $('#archiveEdit').val(produit.archive);
                    $('#carousel').val(produit.carousel);
                    var images_div = "<img id=\"rowImg\" src=\"./assets/images/products/"+produit.images+"\">";

                    $('.imagesPro').append(images_div);

                })
                 $('#updateModalProd').modal();
            });

            //fonction de modification img
                    $('.updateButonImg').on('click', function(event){
                        event.preventDefault();
                        var href = $(this).attr('href');
                        $.get(href, function(produit, status){
                            $('#idp').val(produit.id);
                            $('#produitNom').val(produit.nom);

                            var carousel = produit.carousel;
                            for (var item in carousel) {
                            var images_div = "<img id=\"rowImgCarousel\" src=\"./assets/images/products/"+carousel[item].image+"\">";
                            $('.imagesCarousel').append(images_div);
                            }

                        })
                         $('#updateModalImg').modal();
                    });
                     //fonction de DeleteRowCarousel img
                    $(".DeleteRowCarousel").on("click", function () {
                         const element = document.querySelector('#ImgCarousel');
                         while(element.lastChild) {
                              element.removeChild(element.lastChild);
                         }
                    });



            //$(document).on('click','#save' ,function(){
             $('#save').submit(function(event){
             console.log("Entrez le roleEntrez le roleEntrez le roleEntrez le roleEntrez le roleEntrez le roleEntrez le role")
                var nom = $("#nom").val();
                var description = $("#description").val();
                if(nom == ""){
                    $("#lblNom").html("Entrez le role")
                }else{
                    $.ajax({
                        //url:'[[${@environment.getProperty('api.base.path')}]]/createRole',
                        type:"post",
                        contentType : "application/json",
                        url: '/createRole',
                        dataType : 'json',
                       //data : JSON.stringify(formData),
                       data:{nom:nom,description:description},
                        success:function(data){
                        alert("reussi");
                        $("#addModal").modal("hide");
                        location.reload();
                        }
                    });
                }
             });




});