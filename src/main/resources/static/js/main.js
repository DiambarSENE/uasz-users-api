$(document).ready(function(){
    $('.deleteButton').on('click', function(event){
             event.preventDefault();
            var href = $(this).attr('href');
            $('#deleteModal #deleteId').attr('href',href)
            $('#deleteModal').modal();
    });
});