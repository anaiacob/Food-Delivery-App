import { $, $all, on } from '../common/utils.js';

document.addEventListener('DOMContentLoaded', () => {
    const priceInputs = $all('.menu-price');

    priceInputs.forEach(input => {
        on(input, 'change', () => {
            if (parseFloat(input.value) <= 0) {
                alert('Prețul trebuie să fie mai mare ca 0');
                input.value = '';
            }
        });
    });
});
