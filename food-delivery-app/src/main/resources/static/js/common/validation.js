/* Validation utilities (UI only) */

/* Verifica daca valoarea este goala */
export function isEmpty(value) {
    return !value || value.trim() === '';
}

/* Verifica lungimea minima */
export function minLength(value, length) {
    return value && value.trim().length >= length;
}

/* Afiseaza mesaj de eroare sub input */
export function showError(input, message) {
    clearError(input);

    const error = document.createElement('span');
    error.className = 'form-error';
    error.textContent = message;

    input.parentElement.appendChild(error);
    input.classList.add('has-error');
}

/* Sterge mesajul de eroare */
export function clearError(input) {
    if (!input || !input.parentElement) return;

    const error = input.parentElement.querySelector('.form-error');
    if (error) error.remove();

    input.classList.remove('has-error');
}

/* Verifica in BACKEND daca username-ul exista
 * @returns {Promise<boolean>} true = EXISTA, false = liber
 */
export async function usernameExists(username) {
    if (isEmpty(username) || username.length < 3) {
        return false;
    }

    try {
        const response = await fetch(
            `/auth/check-username?username=${encodeURIComponent(username)}`
        );

        if (!response.ok) {
            return false;
        }

        return await response.json();
    } catch (err) {
        console.error('Username check failed', err);
        return false;
    }
}
