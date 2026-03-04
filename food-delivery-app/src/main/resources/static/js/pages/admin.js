import { $all, on } from '../common/utils.js';

document.addEventListener('DOMContentLoaded', () => {
    const deleteButtons = $all('[data-confirm-delete]');

    deleteButtons.forEach(button => {
        on(button, 'click', (e) => {
            const message = button.dataset.confirmDelete || 'Ești sigur că vrei să ștergi?';
            if (!confirm(message)) {
                e.preventDefault();
            }
        });
    });
});
