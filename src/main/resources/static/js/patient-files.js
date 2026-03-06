$(document).ready(function() {
    console.log('Doctors tabs & actions loaded');

   $(document).ready(function() {
       // Citessc TOȚI parametrii
       const urlParams = new URLSearchParams(window.location.search);
       const tab = urlParams.get('tab') || 'medicalhistory';  // default
       const prescriptionId = urlParams.get('prescription');  // poate fi null

       console.log('Tab:', tab);
       console.log('Prescription ID:', prescriptionId);

       // Activez tab-ul
       switch(tab) {
           case 'consultation':
               $(".js--table-medicalhistory, .js--table-prescription").addClass("d-none");
               $(".js--table-consultation").removeClass("d-none");
               $(".js--consultation").addClass("active");
               break;
           case 'prescription':
               $(".js--table-medicalhistory, .js--table-consultation").addClass("d-none");
               $(".js--table-prescription").removeClass("d-none");
               $(".js--prescription").addClass("active");
               break;
           default:
               $(".js--table-consultation, .js--table-prescription").addClass("d-none");
               $(".js--table-medicalhistory").removeClass("d-none");
               $(".js--medicalhistory").addClass("active");
       }

       $('#monitoring-form').submit(function(e) {
           e.preventDefault();

           // Citește valorile ÎNAINTE
           const bp = $('#bp-input').val();
           const pulse = $('#pulse-input').val();

           // FORMAT: 06.03 și 16:22
           const now = new Date();
           const data = `${String(now.getDate()).padStart(2, '0')}.${String(now.getMonth() + 1).padStart(2, '0')}`;
           const ora = `${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}`;

           $.post('/patient-monitoring', $(this).serialize())
            .done(function() {
                $('#monitoring-form')[0].reset();
                alert('Salvat!');

                $('#monitoring-tbody').prepend(`
                    <tr>
                        <th>${data}</th>     <!-- 06.03 -->
                        <td>${ora}</td>      <!-- 16:22 -->
                        <td>${bp}</td>
                        <td>${pulse} btm</td>
                    </tr>
                `);
            })
            .fail(function() {
                alert('Eroare!');
            });
       });


   });

    var body = $("body");

    // Istoric medical tabs
    body.on("click", ".js--medicalhistory", function() {
        $(".js--table-medicalhistory").removeClass("d-none");
        $(".js--table-consultation").addClass("d-none");
        $(".js--table-prescription").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--medicalhistory").addClass("active");
    });

    // Consultatii tabs
    body.on("click", ".js--consultation", function() {
        $(".js--table-medicalhistory").addClass("d-none");
        $(".js--table-consultation").removeClass("d-none");
        $(".js--table-prescription").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--consultation").addClass("active");
    });

    // Prescriptii tabs
    body.on("click", ".js--prescription", function(){
        $(".js--table-medicalhistory").addClass("d-none");
        $(".js--table-consultation").addClass("d-none");
        $(".js--table-prescription").removeClass("d-none");
        $(".active").removeClass("active");
        $(".js--prescription").addClass("active");
    });

    //Patient tabs
    //1.Files
    body.on("click", ".js--file", function(){
        $(".js--table-file").removeClass("d-none");
        $(".js--table-treatment").addClass("d-none");
        $(".js--table-monitoring").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--file").addClass("active");
        });

    //2.Treatment
    body.on("click",".js--treatment", function(){
        $(".js--table-file").addClass("d-none");
        $(".js--table-treatment").removeClass("d-none");
        $(".js--table-monitoring").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--treatment").addClass("active");
        });

    //3.Monitoring
    body.on("click",".js--monitoring", function(){
        $(".js--table-file").addClass("d-none");
        $(".js--table-treatment").addClass("d-none");
        $(".js--table-monitoring").removeClass("d-none");
        $(".active").removeClass("active");
        $(".js--monitoring").addClass("active");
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

        var consultationDate = $(this).data("consultationDate");
        $("#consultDate").val(consultationDate);

        var dateValue = $(this).data("consultation-date");
            console.log('Date from data:', dateValue);
            $("#consultDate").val(dateValue);
            console.log('Input value after set:', $("#consultDate").val());
 });

    body.on("click", ".js--edit-prescription", function(){
        var prescriptionId = $(this).data("id");
        $("#prescriptionsForm").val(prescriptionId);

        var consultationId = $(this).data("consultationid");
        $("#prescriptionId").val(consultationId);

        var prescriptionMedication = $(this).data("medication");
        $("#prescriptionMedication").val(prescriptionMedication);

        var prescriptionDosage = $(this).data("dosage");
        $("#prescriptionDosage").val(prescriptionDosage);

        var prescriptionFrequency = $(this).data("frequency");
        $("#prescriptionFrequency").val(prescriptionFrequency);

        var prescriptionDuration = $(this).data("duration");
        $("#prescriptionDuration").val(prescriptionDuration);

        var prescriptionNotes = $(this).data("notes");
        $("#prescriptionNotes").val(prescriptionNotes);

        var dateValue = $(this).data("prescription-date");
                    console.log('Date from data:', dateValue);
                    $("#prescriptionDate").val(dateValue);
                    console.log('Input value after set:', $("#prescriptionDate").val());
        });

             body.on("click", ".delete-consult", function() {
                 const $button = $(this);
                 const consultationId = parseInt($button.data("id"));

                 console.log('Șterg ID:', consultationId);

                 if (!confirm("Ești sigur? Consultația va fi ștearsă permanent!")) {
                     return;
                 }

                 $.ajax({
                     url: `/patient-file/deleteConsultation/${consultationId}`,
                     type: 'DELETE',
                     success: function(response) {
                         console.log('Răspuns ștergere:', response);

                         if (response.success) {
                             const $card = $button.closest('.card.border.border-start-0.rounded-3.shadow-sm.position-relative.mb-5');
                             $card.fadeOut(400, function() {
                                 $card.remove();  // Dispare consultatia fara refresh la pagina
                             });

                             // Mesaj success
                             alert(response.message);
                         } else {
                             alert('Eroare: ' + response.message);
                         }
                     },
                     error: function(xhr) {
                         console.error('Eroare AJAX:', xhr);
                         alert('Eroare server: ' + (xhr.responseJSON?.message || 'Încearcă din nou'));
                     }
                 });
             });


             $("body").on("click", ".js--delete-prescription", function(e) {
                 e.preventDefault(); // oprește orice event default

                 var $button = $(this);
                 var $row = $button.closest('tr');
                 var prescriptionId = $button.data("id");

                 if (confirm("Sigur ștergi această prescripție?")) {
                     $.ajax({
                         url: `/patient-file/deletePrescription/${prescriptionId}`,
                         type: 'DELETE',
                         success: function(response) {
                             if (response.success) {
                                 $row.fadeOut(400, function() {
                                     $(this).remove(); // șterge row-ul din DOM

                                     // Opțional: actualizează counter-ul de prescripții
                                     var count = parseInt($("#prescriptionCount").text()) - 1;
                                     $("#prescriptionCount").text(count);
                                 });
                             } else {
                                 alert(response.message);
                             }
                         },
                         error: function(xhr) {
                             alert("Eroare la ștergere: " + (xhr.responseJSON?.message || "Necunoscută"));
                         }
                     });
                 }
             });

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