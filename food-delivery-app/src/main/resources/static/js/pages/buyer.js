import { $, $all, on } from '../common/utils.js';

document.addEventListener('DOMContentLoaded', () => {
    const addToCartButtons = $all('[data-add-to-cart]');

    addToCartButtons.forEach(button => {
        on(button, 'click', () => {
            button.textContent = 'Adăugat';
            button.disabled = true;
            button.classList.add('btn--secondary');
        });
    });
});
