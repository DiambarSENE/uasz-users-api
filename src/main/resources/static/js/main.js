$(document).ready(function(){
    $('.deleteButton').on('click', function(event){
             event.preventDefault();
            var href = $(this).attr('href');
            $('#deleteModal #deleteId').attr('href',href)
            $('#deleteModal').modal();
    });



       //suppression
        $('.replaceText').on('click', function(event){
             event.preventDefault();
            var href = $(this).attr('href');
             $.get(href, function(categorie, status){
            $('#nomCat').val(categorie.nom);
        })


    });
});

