$(document).ready(function() {
    console.log('Doctors tabs & actions loaded');

    var body = $("body");

    // Istoric medical tabs
    body.on("click", ".js--medicalhistory", function() {
        $(".js--table-medicalhistory").removeClass("d-none");
        $(".js--table-consultation").addClass("d-none");
        $(".js--table-prescription").addClass("d-none");
    });

    // Consultatii tabs
    body.on("click", ".js--consultation", function() {
        $(".js--table-medicalhistory").addClass("d-none");
        $(".js--table-consultation").removeClass("d-none");
        $(".js--table-prescription").addClass("d-none");
    });

    // Prescriptii tabs
    body.on("click", ".js--prescription", function(){
        $(".js--table-medicalhistory").addClass("d-none");
        $(".js--table-consultation").addClass("d-none");
        $(".js--table-prescription").removeClass("d-none");
    });

    body.on("click", ".js--edit-consultation", function(){
    var consultationId = $(this).data("id");
    console.log(consultationId);
    $("#consultForm").val(consultationId); //am setat o valoare noua la id

    var consultationReason = $(this).data("reason");
    $("#consultReason").val(consultationReason);

    var consultationSymptoms = $(this).data("symptoms");
    $("#consultSymptoms").val(consultationSymptoms);

    var consultationDiagnosis = $(this).data("diagnosis");
    $("#consultDiagnosis").val(consultationDiagnosis);

    var consultationRecomendation = $(this).data("recomendation");
    $("#consultRecomendation").val(consultationRecomendation);

    var consultationTreatment = $(this).data("treatment");
    $("#consultTreatment").val(consultationTreatment);
    });

    var consultationDate = $(this).data("consultationDate");
    $("#consultDate").val(consultationDate);

});


    function toggleEdit(button) {
        const fields = document.querySelectorAll(".editable-field");
        const isDisabled = fields[0].disabled;
        if (isDisabled) {
            button.innerText = "Salvează";
            button.classList.remove("btn-primary");
            button.classList.add("btn-success");
        } else{
            document.getElementById("form-medicalhistory").submit();
            buttontton.innerText = "Editează";
            button.classList.remove("btn-success");
            button.classList.add("btn-primary");
        }
         fields.forEach(field => {
                    field.disabled = !isDisabled;
                    field.style.resize = isDisabled ? "vertical" : "none";
                });
    }

