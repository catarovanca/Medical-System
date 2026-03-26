$(document).ready(function() {
    var body = $("body"); //atasez evenimente pe elementul body

    //cand se schimba valoarea elementului cu id-ul 'appointmentDate' ,executa functia asta:
    body.on("change","#appointmentDate" ,function(){
    //afisez intr-un pop-up valoarea aleasa pt data
    alert($(this).val());
    //iau valoarea din input
    const date = $(this).val();
        //verific ca nu este goala, ca este o data valida
        if (date) {
            //trimit data catre endpoint-ul '/availableHours'
            $.post('/availableHours', { date: date })
                .done(function(oreLibere) {
                console.log(oreLibere);
                    //gasesc dropdown-ul cu orele
                    const select = $('#appointmentTime');
                    //sterg toate optiunile existente din dropdown
                    select.empty();
                    //adaug prima optiune ca placeholder
                    select.append('<option value="">Ore disponibile:</option>');
                    //pentru fiecare ora libera primita, adaug o optiune in dropdown
                    oreLibere.forEach(ora => {
                        select.append(`<option value="${ora}">${ora}</option>`);
                    });
                });
        }
    });
});
