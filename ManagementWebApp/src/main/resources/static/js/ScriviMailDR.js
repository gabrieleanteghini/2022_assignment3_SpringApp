$(document).ready(function()
{
    $("button[name='button-modifica']").click(function(){
        var base_url = window.location.origin;
        var action_url = base_url + $("form[name='scrivi-mail']").attr("action");
        var destinatario = $("form[name='scrivi-mail']").find("input[name='receiver']").val();
        var messaggio = $("form[name='scrivi-mail']").find("textarea[name='mail_body']").val();
        var idUtente = $("form[name='scrivi-mail']").find("input[name='sender']").val();
        if(destinatario && messaggio)
        {
            $.ajax({
                url: action_url,
                data: {
                    receiver: destinatario,
                    mail_body: messaggio,
                    sender: idUtente
                },
                method: "POST"
            }).done(function(msg){
                alert(msg);
                window.location.replace(base_url + "/Home/Email?idUtente="+idUtente);
            }).fail(function(msg){
                alert(msg)
            });
        }
    });
});