import {
    isEmpty,
    minLength,
    showError,
    clearError,
    usernameExists
} from '../common/validation.js';

document.addEventListener('DOMContentLoaded', () => {

    const form = document.querySelector('.auth-form');
    if (!form) return;

    const username = document.querySelector('#username');
    const password = document.querySelector('#password');
    const confirmPassword = document.querySelector('#confirmPassword');

    /* Username check (REGISTER) */
    if (username && confirmPassword) {
        let timeout;

        username.addEventListener('input', () => {
            clearTimeout(timeout);

            timeout = setTimeout(async () => {
                if (!minLength(username.value, 3)) {
                    showError(username, 'Username prea scurt');
                    return;
                }

                const exists = await usernameExists(username.value);

                if (exists) {
                    showError(username, 'Username deja folosit');
                } else {
                    clearError(username);
                }
            }, 400);
        });
    }

    /* Form submit validation */
    form.addEventListener('submit', async (e) => {
        let valid = true;

        if (username) {
            if (isEmpty(username.value) || !minLength(username.value, 3)) {
                showError(username, 'Username invalid');
                valid = false;
            } else {
                clearError(username);
            }
        }

        if (password) {
            if (isEmpty(password.value) || !minLength(password.value, 4)) {
                showError(password, 'Parola prea scurtă');
                valid = false;
            } else {
                clearError(password);
            }
        }

        if (confirmPassword) {
            if (password.value !== confirmPassword.value) {
                showError(confirmPassword, 'Parolele nu coincid');
                valid = false;
            } else {
                clearError(confirmPassword);
            }
        }

        if (username && confirmPassword) {
            const exists = await usernameExists(username.value);
            if (exists) {
                showError(username, 'Username deja folosit');
                valid = false;
            }
        }

        if (!valid) {
            e.preventDefault();
        }
    });
});
