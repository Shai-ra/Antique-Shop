document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll("[data-confirm]").forEach(function (element) {
        element.addEventListener("click", function (event) {
            var message = element.getAttribute("data-confirm") || "Are you sure?";
            if (!window.confirm(message)) {
                event.preventDefault();
            }
        });
    });

    document.querySelectorAll(".qty-input").forEach(function (input) {
        input.addEventListener("change", function () {
            if (input.form) {
                input.form.submit();
            }
        });
    });

    var previewInputs = document.querySelectorAll("input[type='file'][data-preview]");
    previewInputs.forEach(function (input) {
        input.addEventListener("change", function () {
            var preview = document.getElementById(input.getAttribute("data-preview"));
            if (!preview) {
                return;
            }
            preview.innerHTML = "";
            Array.prototype.forEach.call(input.files, function (file) {
                var reader = new FileReader();
                reader.onload = function (event) {
                    var img = document.createElement("img");
                    img.src = event.target.result;
                    img.className = "thumb";
                    preview.appendChild(img);
                };
                reader.readAsDataURL(file);
            });
        });
    });

    var mainImage = document.getElementById("mainImage");
    document.querySelectorAll(".thumb-img").forEach(function (thumb) {
        thumb.addEventListener("click", function () {
            if (mainImage) {
                mainImage.src = thumb.src;
            }
        });
    });
});
