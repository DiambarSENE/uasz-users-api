/*
Template Name: Vegishop - Online Grocery Supermarket HTML Template
Author: Gurdeep Osahan
Author URI: https://wrapbootstrap.com/user/gurdeep
Version: 1.0
*/

(function($) {
"use strict"; // Start of use strict

// Tooltip
$('[data-toggle="tooltip"]').tooltip();

// Categories Slider
$('.categories-slider').slick({
  slidesToScroll: 3,
  slidesToShow: 8,
  arrows: true,
  responsive: [
    {
      breakpoint: 768,
      settings: {
        arrows: false,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 3
      }
    },
    {
      breakpoint: 480,
      settings: {
        arrows: false,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 3
      }
    }
  ]
});

// Categories Slider
$('.promo-slider').slick({
  slidesToShow: 3,
  arrows: true,
  dots: true,
  infinite: true,
  responsive: [
    {
      breakpoint: 768,
      settings: {
        arrows: false,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 1
      }
    },
    {
      breakpoint: 480,
      settings: {
        arrows: false,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 1
      }
    }
  ]
});

// Osahan Slider
$('.osahan-slider').slick({
  centerMode: false,
  slidesToShow: 1,
  arrows: false,
  dots: true
});

// Recommend Slider
$('.recommend-slider2').slick({
  infinite: true,
  speed: 300,
  slidesToShow: 1,
  adaptiveHeight: true,
  centerMode: true,
  arrows: false,
  dots: true,
  autoplay: true
  
});

// Recommend Slider
$('.recommend-slider').slick({
  infinite: true,
  speed: 300,
  slidesToShow: 1,
  adaptiveHeight: true,
  arrows: false,
  dots: true,
  autoplay: true
});

// Trending Slider
$('.trending-slider').slick({
  centerPadding: '30px',
  slidesToShow: 4,
  arrows: true,
  autoplay: true,
  responsive: [
    {
      breakpoint: 768,
      settings: {
        arrows: true,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 1
      }
    },
    {
      breakpoint: 480,
      settings: {
        arrows: true,
        centerMode: true,
        centerPadding: '40px',
        slidesToShow: 1
      }
    }
  ]
});

// Sidebar
var $main_nav = $('#main-nav');
  var $toggle = $('.toggle');

  var defaultOptions = {
      disableAt: false,
      customToggle: $toggle,
      levelSpacing: 40,
      navTitle: 'gurdeeposahan',
      levelTitles: true,
      levelTitleAsBack: true,
      pushContent: '#container',
      insertClose: 2
  };

// call our plugin
var Nav = $main_nav.hcOffcanvasNav(defaultOptions);  

// Dark Mode
const toggleSwitch = document.querySelector('.theme-switch input[type="checkbox"]');
const currentTheme = localStorage.getItem('theme');
if (currentTheme) {
    document.documentElement.setAttribute('class', currentTheme);
  
    if (currentTheme === 'dark') {
        toggleSwitch.checked = true;
    }
}
function switchTheme(e) {
    if (e.target.checked) {
        document.documentElement.setAttribute('class', 'dark');
        localStorage.setItem('theme', 'dark');
    }
    else {        document.documentElement.setAttribute('class', 'light');
          localStorage.setItem('theme', 'light');
    }    
}
toggleSwitch.addEventListener('change', switchTheme, false);

})(jQuery); // End of use strict

// Quantity JS
jQuery(document).ready(function(){
  // This button will increment the value
  $('.qtyplus').click(function(e){
      // Stop acting like a button
      e.preventDefault();
      // Get the field name
      fieldName = $(this).attr('field');
      prixUnitaire = $('#prixUnitaire'+fieldName).val()
      csrfValue = $('input[name=_csrf]').val()

      $.ajax({
          type: 'POST',
          url: '/addToCart',
          data: {
                prixUnitaire:prixUnitaire,
                id: fieldName,
                _csrf: csrfValue
          },
          success: function(response) {
              $('#nbrProduit').text(parseInt($('#nbrProduit').text())+1)
              // Get its current value
              var currentVal = parseInt($('#quantity'+fieldName).val());
              // If is not undefined
              if (!isNaN(currentVal)) {
                  // Increment
                $('#quantity'+fieldName).val(parseInt($('#quantity'+fieldName).val())+1)
              } else {
                  // Otherwise put a 0 there
                  $('#quantity'+fieldName).val(1);
              }
               refresh();

                //qtyplus
                refreshD();
              refreshDiv();
              refreshDiv1();
              refreshDiv2();
              refreshpagespartie();
          },
          error: function(err){
            alert('err')
            console.log(err)
          }
      });
  });

  // This button will decrement the value till 0
  $(".qtyminus").click(function(e) {
      // Stop acting like a button
      e.preventDefault();
      // Get the field name
      fieldName = $(this).attr('field');
      prixUnitaire = $('#prixUnitaire'+fieldName).val()
      csrfValue = $('input[name=_csrf]').val()
      $.ajax({
                type: 'POST',
                url: '/deleteToCart',
                data: {
                     prixUnitaire:prixUnitaire,
                     id: fieldName,
                     _csrf: csrfValue
                },
               success: function(response) {
                    var currentVal = parseInt($('#quantity'+fieldName).val());
                    // If is not undefined
                    if (!isNaN(currentVal) && currentVal > 0) {
                        // Increment
                        $('#nbrProduit').text(parseInt($('#nbrProduit').text())-1)
                        $('#quantity'+fieldName).val(parseInt($('#quantity'+fieldName).val())-1)

                    }else {
                       // Otherwise put a 0 there
                       $('#quantity'+fieldName).val(1);
                   }
                    refresh();

                    //qtyminus1
                    refreshD();
                     refreshDiv();
                     refreshDiv1();
                     refreshDiv2();
                     refreshpagespartie();
               },
               error: function(err){
                    console.log(err)
               }
  });
});
function refresh() {
    $('#refresh'+fieldName).load(location.href + " #refresh"+fieldName);
}
function refreshpagespartie() {
    $('#refreshpagespartie').load(location.href + " #refreshpagespartie");
}
function refreshDiv() {
    $('#refreshDiv'+fieldName).load(location.href + " #refreshDiv"+fieldName);
}
function refreshDiv1() {
    $('#refreshDiv1'+fieldName).load(location.href + " #refreshDiv1"+fieldName);
}
function refreshDiv2() {
    $('#refreshDiv2'+fieldName).load(location.href + " #refreshDiv2"+fieldName);
}
function refreshD() {
    $('#refreshD'+fieldName).load(location.href + " #refreshD"+fieldName);
}


function refreshpage() {
    $('#refreshpage'+fieldName).load(location.href + " #refreshpage"+fieldName);
}
function refreshpartie1() {
    $('#refreshpartie1').load(location.href + " #refreshpartie1");
}
function refreshpartie3() {
    $('#refreshpartie3').load(location.href + " #refreshpartie3");
}

});


/*jQuery(document).ready(function(){
  // This button will increment the value
  $('').click(function(e){
      // Stop acting like a button
      e.preventDefault();
      // Get the field name
      fieldName = $(this).attr('field');
      prixUnitaire = $('#prixUnitaire'+fieldName).val()
      csrfValue = $('input[name=_csrf]').val()

      $.ajax({
          type: 'POST',
          url: '/addToPanier',
          data: {
                prixUnitaire:prixUnitaire,
                id: fieldName,
                _csrf: csrfValue
          },
          success: function(response) {
              $('#nbrProduit').text(parseInt($('#nbrProduit').text())+1)

              // Get its current value
              var currentVal = parseInt($('#quantity'+fieldName).val());
              // If is not undefined
              if (!isNaN(currentVal)) {
                  // Increment
                $('#quantity'+fieldName).val(parseInt($('#quantity'+fieldName).val())+1)
              } else {
                  // Otherwise put a 0 there
                  $('#quantity'+fieldName).val(1);
              }
               refreshD();
               refreshDiv();
               refreshDiv1();
               refreshDiv2();
               refreshpagespartie();
               //refreshpage();
               //refreshpartie1();
               //refreshpartie3();


          },
          error: function(err){
            alert('err')
            console.log(err)
          }
      });


  });




  // This button will decrement the value till 0
  $("").click(function(e) {
      // Stop acting like a button
      e.preventDefault();
      // Get the field name
      fieldName = $(this).attr('field');
      prixUnitaire = $('#prixUnitaire'+fieldName).val()
      csrfValue = $('input[name=_csrf]').val()
      $.ajax({
                type: 'POST',
                url: '/deleteToCart',
                data: {
                     prixUnitaire:prixUnitaire,
                     id: fieldName,
                      _csrf: csrfValue
                },
                   success: function(response) {
                        // Get its current value
                      var currentVal = parseInt($('#quantity'+fieldName).val());

                      // If is not undefined
                      if (!isNaN(currentVal) && currentVal > 0) {
                          // Increment
                         $('#nbrProduit').text(parseInt($('#nbrProduit').text())-1)
                        $('#quantity'+fieldName).val(parseInt($('#quantity'+fieldName).val())-1)
                      } else {
                          // Otherwise put a 0 there
                          $('#quantity'+fieldName).val(1);

                      }
                        refreshD();
                         refreshDiv();
                         refreshDiv1();
                         refreshDiv2();
                         refreshpagespartie();
                  },
                  error: function(err){
                      console.log(err)
                  }

  });
});

});
*/