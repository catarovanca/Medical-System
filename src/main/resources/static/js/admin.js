// admin-tabs.js - Versiune completă și corectă
$(document).ready(function() {
    console.log('Admin tabs & actions loaded');

    var body = $("body");

    // Utilizatori tabs (codul tău existent - OK)
    body.on("click", ".js--users", function() {
        $(".js--table-users").removeClass("d-none");
        $(".js--table-doctor").addClass("d-none");
        $(".js--table-settings").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--users").addClass("active");
    });

    // Doctori tabs (codul tău existent - OK)
    body.on("click", ".js--doctor", function() {
        $(".js--table-users").addClass("d-none");
        $(".js--table-doctor").removeClass("d-none");
        $(".js--table-settings").addClass("d-none");
        $(".active").removeClass("active");
        $(".js--doctor").addClass("active");
    });

    // Settings tabs (codul tău existent - OK)
    body.on("click", ".js--settings", function() {
        $(".js--table-users").addClass("d-none");
        $(".js--table-doctor").addClass("d-none");
        $(".js--table-settings").removeClass("d-none");
        $(".active").removeClass("active");
        $(".js--settings").addClass("active");
    });

    // Toggle status doctori (NOU - cu jQuery & event delegation)
    body.on("click", ".js--status-toggle", function() {
        const $btn = $(this);
        const $row = $btn.closest("tr");
        const $status = $row.find(".js--status");
        const doctorId = $btn.data("id");
        let currentStatus = $btn.data("status");
        const newStatus = currentStatus === 'activ' ? 'inactiv' : 'activ';

        $.ajax({
            url: `/admin/toggle-doctor-status/${doctorId}`,
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({ status: newStatus }),
            headers: {
                'X-CSRF-TOKEN': $('meta[name="csrf-token"]').attr('content')
            },
            success: function(data) {
                if (data.success) {
                    // Update UI
                    $btn.text(newStatus === 'activ' ? 'Dezactiveaza' : 'Activeaza')
                    $btn.data('status', newStatus);
                    $status.text(newStatus === 'activ' ? 'Activ' : 'Inactiv');
                    if(currentStatus === 'activ')
                    {
                        $status.removeClass('bg-success')
                    }
                    else{
                     $status.removeClass('bg-primary')
                    }

                    $status.addClass(newStatus === 'inactiv' ? 'bg-primary' : 'bg-success')

                }
            },
            error: function() {
                alert('Eroare la actualizare status!');
            }
        });
    });

    // Delete doctor (NOU - cu jQuery & event delegation)
    body.on("click", ".delete-btn", function() {
        if (confirm('Sigur ștergi acest doctor?')) {
            const doctorId = $(this).data("id");

            $.ajax({
                url: `/admin/deleteDoctor/${doctorId}`,
                method: 'DELETE',
                success: function(data) {
                    if (data.success) {
                        // Elimină rândul din tabel (fără reload)
                        $(`tr[data-doctor-id="${doctorId}"]`).fadeOut(300, function() {
                            $(this).remove();
                        });
                    }
                },
                error: function() {
                    alert('Eroare la ștergere!');
//                    location.reload();
                }
            });
        }
    });
});
