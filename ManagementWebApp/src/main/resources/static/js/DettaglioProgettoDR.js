$(document).ready(function()
{
    var readonly = true;
    //Imposta tutti gli attributi a readonly
    $(".informazioni-progetto").find("input, textarea").each(function(index, el)
    {
        el.setAttribute('readonly', readonly);
    });
    $(".informazioni-progetto").find("select").each(function(index, el) {
        el.setAttribute("disabled", readonly);
    });
    $(".mwa-button[name='button-modifica']").click(function()
    {
        $(".informazioni-progetto").find("input,textarea").each(function(index, el)
        {
            if(readonly)
            {
                $(".mwa-button[name='button-salva']").prop("disabled", false);
                el.removeAttribute('readonly');
                $("button[name='button-rimuovi-membro']").css("visibility", "visible");
                $("button[name='button-aggiungi-membro']").css("visibility","visible");
            } else {
                $(".mwa-button[name='button-salva']").prop("disabled", true);
                el.setAttribute('readonly', readonly);
                $("button[name='button-rimuovi-membro']").css("visibility","hidden");
                $("button[name='button-aggiungi-membro']").css("visibility","hidden");
            }
        });
        $(".informazioni-progetto").find("select").each(function(index, el){
            if(readonly){
                el.removeAttribute('disabled');
            } else {
                el.setAttribute("disabled", readonly);
            }
        });
        readonly = !readonly;
    });

    $(".mwa-button[name='button-salva']").click(function()
    {
        $(".informazioni-progetto").find("input").each(function(index, el)
        {
            el.setAttribute('readonly', true);
        });
        //CHIAMATA API SALVA
    $(".informazioni-progetto").find(".mwa-form[name='form-info-progetto']").submit();
    });

    $("button[name='button-aggiungi-membro']").click(function() {
        var table = $(".table-aggiungi-membro");
        var ruolo = table.find("input[name='ruolo']").val();
        var idProgetto = table.find("input[name='idProgetto']").val();
        var idUtente = table.find("select[name='idUtente']").val();
        if(ruolo && idUtente && idProgetto){
            //Aggiungi
            var saveurl = window.location.origin;
            saveurl += table.find("form").attr("action");
            console.log(saveurl);
            $.ajax({
                url: saveurl,
                data: {
                    idProgetto: idProgetto,
                    idUtente: idUtente,
                    ruolo: ruolo
                },
                method: "POST"
            }).done(function (msg) {
                alert(msg);
                location.reload();
            }).fail(function(error) {
                alert(error);
            });
        }
    });

    $("button[name='button-rimuovi-membro']").click(function() {
        var source = $("button[name='button-rimuovi-membro']");
        var idUtente = source.find("input[name='idUtente']").val();
        var idProgetto = source.find("input[name='idProgetto']").val();
        if(idUtente && idProgetto){
            //Aggiungi
            var deleteurl = window.location.origin;
            deleteurl += source.find("form").attr("action");
            $.ajax({
                url: deleteurl,
                data: {
                    idProgetto: idProgetto,
                    idUtente: idUtente
                },
                method: "POST"
            }).done(function (msg) {
                alert(msg);
                location.reload();
            }).fail(function(error) {
                alert(error);
            });
        }
    });
});