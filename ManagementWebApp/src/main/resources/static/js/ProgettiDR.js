$(document).ready(function ()
{   
	$('div[name="ricerca-stato"]').css("display", "none");
	$('div[name="ricerca-project-manager"]').css("display", "none");
	$('div[name="ricerca-membro-team"]').css("display", "none");
	
	$('.ricerca-progetti').click(function(){
            $('.box-ricerca').toggle();
    });
    
    if($('div.box-ricerca select').change(function(){
		if($('div.box-ricerca select').val() == "Nome"){
				$('div[name="ricerca-nome"]').css("display", "block");
				$('div[name="ricerca-stato"]').css("display", "none");
				$('div[name="ricerca-project-manager"]').css("display", "none");
				$('div[name="ricerca-membro-team"]').css("display", "none");
				
				$('select[name="StatoProgetto"]').val("");
				$('select[name="projectManager_idUtente"]').val("");
				$('select[name="membroTeam_idUtente"]').val("");
		}	
		else if($('div.box-ricerca select').val() == "Stato"){
				$('div[name="ricerca-nome"]').css("display", "none");
				$('div[name="ricerca-stato"]').css("display", "block");
				$('div[name="ricerca-project-manager"]').css("display", "none");
				$('div[name="ricerca-membro-team"]').css("display", "none");
				
				$('input[name="NomeProgetto"]').val("");
				$('select[name="projectManager_idUtente"]').val("");
				$('select[name="membroTeam_idUtente"]').val("");
		}	
		else if($('div.box-ricerca select').val() == "ProjectManager"){
				$('div[name="ricerca-nome"]').css("display", "none");
				$('div[name="ricerca-stato"]').css("display", "none");
				$('div[name="ricerca-project-manager"]').css("display", "block");
				$('div[name="ricerca-membro-team"]').css("display", "none");
				
				$('input[name="NomeProgetto"]').val("");
				$('select[name="StatoProgetto"]').val("");
				$('select[name="membroTeam_idUtente"]').val("");
		}	
		else if($('div.box-ricerca select').val() == "MembroTeam"){
				$('div[name="ricerca-nome"]').css("display", "none");
				$('div[name="ricerca-stato"]').css("display", "none");
				$('div[name="ricerca-project-manager"]').css("display", "none");
				$('div[name="ricerca-membro-team"]').css("display", "block");
				
				$('input[name="NomeProgetto"]').val("");
				$('select[name="StatoProgetto"]').val("");
				$('select[name="projectManager_idUtente"]').val("");
		}	
	}));
	  

    //Gestione tooltip
    $(".tooltip").each(function(index, elem)
    {   
        function setVisible(e)
        {
            $(e).css("display", "block");
            $(e).css("visibility", "visible");
            $(e).css("opacity", 1);
        };
        function setHidden(e)
        {
            $(e).css("display", "none");
            $(e).css("visibility", "hidden");
            $(e).css("opacity", 0);
        };
        $(elem).click(function() {
            var text = $(elem).find(".tooltiptext");
            var visibile = text.is(":visible");
            $(".tooltiptext").each(function(ind, el) { setHidden(el); });
            
            if(!visibile)
            {
                setVisible(text);
            } else {
                setHidden(text);
            }

        });
    });

    //Gestione Click su nome progetto
    $("form[name='form-progetto']").each(function(index, form)
    {
        $(form).find(".nome-progetto").click(function()
        {
            form.submit();
        });
    });
    
     
});