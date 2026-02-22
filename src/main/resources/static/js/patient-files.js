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

});