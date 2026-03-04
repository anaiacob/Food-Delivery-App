/* Common UI Utilities */

/**
 * Select single element
 * @param {string} selector
 * @returns {HTMLElement|null}
 */
export function $(selector) {
    return document.querySelector(selector);
}

/**
 * Select multiple elements
 * @param {string} selector
 * @returns {NodeListOf<HTMLElement>}
 */
export function $all(selector) {
    return document.querySelectorAll(selector);
}

/**
 * Toggle CSS class
 * @param {HTMLElement} element
 * @param {string} className
 */
export function toggleClass(element, className) {
    if (!element) return;
    element.classList.toggle(className);
}

/**
 * Add event listener safely
 * @param {HTMLElement} element
 * @param {string} event
 * @param {Function} callback
 */
export function on(element, event, callback) {
    if (!element) return;
    element.addEventListener(event, callback);
}
