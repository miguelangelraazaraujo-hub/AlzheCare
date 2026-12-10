

$(function() {
    // Create the app
    var app = new Hnd.App({
      searchEngineMinChars: 3,
      searchEngineAccentInsensitive: true,
      inlineTocMaxLevels: 2
    });
    // Update translations
    hnd_ut(app);
    // Instanciate imageMapResizer
    imageMapResize();
    // Custom JS
    try{

/* Sincronización del tema con AlzheCare */

(function () {

    function applyAlzheCareTheme() {
        var theme = "light";

        try {
            theme = localStorage.getItem("theme") === "dark"
                ? "dark"
                : "light";
        } catch (error) {
            theme = "light";
        }

        document.documentElement.setAttribute(
            "data-theme",
            theme
        );
    }

    // Aplicar el tema al abrir la documentación
    applyAlzheCareTheme();

    // Detectar cambios realizados desde la aplicación
    window.addEventListener("storage", function (event) {
        if (event.key === "theme" || event.key === null) {
            applyAlzheCareTheme();
        }
    });

})();
}catch(e){console.warn("Exception in custom JavaScript Code:", e);}
    // Boot the app
    app.Boot();
});
