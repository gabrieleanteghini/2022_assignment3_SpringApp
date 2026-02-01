$(document).ready(function()
{
    $(".messaggio").click(function()
    {
        $(this).find("form").submit();
    });

    $(".button-new-mail").click(function (){
        $(this).find("form").submit();
    });
    
});