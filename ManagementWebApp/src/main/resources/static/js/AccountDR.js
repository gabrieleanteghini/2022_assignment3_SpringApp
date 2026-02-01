$(document).ready(function()
{
    $(".Style_Button").each(function(index, el)
    {
        var href = $(el).find("a").attr("href");
        $(el).click(function(e) 
        { 
            location.href = href;
        });
    });
});