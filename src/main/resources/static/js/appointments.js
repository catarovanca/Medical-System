$(document).ready(function() {
    var body = $("body");

    body.on("change","#appointmentDate" ,function(){
    alert($(this).val());
    const date = $(this).val();
        if (date) {
            $.post('/availableHours', { date: date })
                .done(function(oreLibere) {
                console.log(oreLibere);
                    const select = $('#appointmentTime');
                    select.empty();
                    select.append('<option value="">Ore disponibile:</option>');
                    oreLibere.forEach(ora => {
                        select.append(`<option value="${ora}">${ora}</option>`);
                    });
                });
        }
    });

});
