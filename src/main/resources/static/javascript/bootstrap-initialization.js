document.addEventListener('DOMContentLoaded', (event) => {

    // toasts
    const toastElList = document.querySelectorAll('.toast')
    const toastList = [...toastElList].map(toastEl => new bootstrap.Toast(toastEl, {}))

    // tooltips
    const tooltipTriggerList = document.querySelectorAll('[data-bs-toggle="tooltip"]')
    const tooltipList = [...tooltipTriggerList].map(tooltipTriggerEl => new bootstrap.Tooltip(tooltipTriggerEl))

    // Form funv
    document.querySelectorAll('form').forEach(function (form) {
        form.addEventListener('submit', function () {
            form.querySelectorAll('button[type="submit"]').forEach(function (button) {
                const spinner = button.querySelector('.spinner-border');
                if (spinner) {
                    spinner.classList.remove('visually-hidden');
                }
                button.setAttribute('disabled', 'disabled');
            });
        });
    });

    // validate forms
    document.querySelectorAll('.needs-validation').forEach(form => {
        form.addEventListener('submit', event => {
            if (!form.checkValidity()) {
                event.preventDefault()
                event.stopPropagation()
            }

            // Buttons weer inschakelen
            form.querySelectorAll('button[type="submit"]').forEach(function (button) {
                button.removeAttribute('disabled');

                const spinner = button.querySelector('.spinner-border');
                if (spinner) {
                    spinner.classList.add('visually-hidden');
                }
            });

            form.classList.add('was-validated')
        }, false)
    });


});
