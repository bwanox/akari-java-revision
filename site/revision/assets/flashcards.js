/* Akari Java v3 — flashcards : logique de navigation sans réseau ni dépendance. */
(function (global) {
  'use strict';

  function toArray(list) {
    return Array.prototype.slice.call(list || []);
  }

  function createDeck(root, opts) {
    opts = opts || {};
    var random = opts.random || Math.random;
    var cards = toArray(root.querySelectorAll('[data-fc-card]'));
    if (!cards.length) return null;

    var el = function (name) { return root.querySelector('[data-fc="' + name + '"]'); };
    var ui = {
      progress: el('progress'),
      known: el('known'),
      stage: el('stage'),
      prev: el('prev'),
      flip: el('flip'),
      next: el('next'),
      know: el('know'),
      shuffle: el('shuffle'),
      reset: el('reset')
    };
    var dots = toArray(root.querySelectorAll('[data-fc-dot]'));

    var order = cards.slice();
    var index = 0;
    var flipped = false;
    var known = [];

    function cardId(card) { return card.getAttribute('data-fc-card'); }

    function render() {
      cards.forEach(function (card) {
        var active = card === order[index];
        card.classList.toggle('is-active', active);
        card.classList.toggle('is-flipped', active && flipped);
        card.classList.toggle('is-known', known.indexOf(cardId(card)) !== -1);
        var answer = card.querySelector('[data-fc="answer"]');
        if (answer) answer.hidden = !(active && flipped);
      });
      if (ui.progress) ui.progress.textContent = 'Carte ' + (index + 1) + ' / ' + order.length;
      if (ui.known) {
        ui.known.textContent = known.length + ' / ' + cards.length +
          ' ' + (known.length === 1 ? 'connue' : 'connues');
      }
      if (ui.prev) ui.prev.disabled = index === 0;
      if (ui.next) ui.next.disabled = index === order.length - 1;
      if (ui.flip) {
        ui.flip.textContent = flipped ? 'Masquer la réponse' : 'Afficher la réponse';
        ui.flip.setAttribute('aria-expanded', flipped ? 'true' : 'false');
      }
      dots.forEach(function (dot, i) {
        dot.setAttribute('aria-current', i === index ? 'true' : 'false');
        dot.classList.toggle('is-known', known.indexOf(cardId(order[i])) !== -1);
      });
    }

    function flipCard() {
      flipped = !flipped;
      render();
    }

    function goTo(i) {
      if (i < 0 || i >= order.length || i === index) {
        if (i === index) { flipped = false; render(); }
        return;
      }
      index = i;
      flipped = false;
      render();
    }

    function next() { goTo(index + 1); }
    function prev() { goTo(index - 1); }

    function markKnown() {
      var id = cardId(order[index]);
      if (known.indexOf(id) === -1) known.push(id);
      if (index < order.length - 1) {
        index += 1;
        flipped = false;
      }
      render();
    }

    function shuffle() {
      for (var i = order.length - 1; i > 0; i--) {
        var j = Math.floor(random() * (i + 1));
        var tmp = order[i];
        order[i] = order[j];
        order[j] = tmp;
      }
      index = 0;
      flipped = false;
      render();
    }

    function reset() {
      order = cards.slice();
      index = 0;
      flipped = false;
      known = [];
      render();
    }

    if (ui.flip) ui.flip.addEventListener('click', flipCard);
    if (ui.next) ui.next.addEventListener('click', next);
    if (ui.prev) ui.prev.addEventListener('click', prev);
    if (ui.know) ui.know.addEventListener('click', markKnown);
    if (ui.shuffle) ui.shuffle.addEventListener('click', shuffle);
    if (ui.reset) ui.reset.addEventListener('click', reset);
    dots.forEach(function (dot, i) {
      dot.addEventListener('click', function () { goTo(i); });
    });
    if (ui.stage) {
      ui.stage.addEventListener('keydown', function (e) {
        if (e.key === 'ArrowRight') { e.preventDefault(); next(); }
        else if (e.key === 'ArrowLeft') { e.preventDefault(); prev(); }
        else if (e.key === ' ' || e.key === 'Enter') { e.preventDefault(); flipCard(); }
      });
    }

    render();

    return {
      render: render,
      flip: flipCard,
      next: next,
      prev: prev,
      goTo: goTo,
      markKnown: markKnown,
      shuffle: shuffle,
      reset: reset,
      state: function () {
        return {
          index: index,
          flipped: flipped,
          known: known.slice(),
          order: order.map(cardId)
        };
      }
    };
  }

  function mountAll(doc, opts) {
    return toArray(doc.querySelectorAll('[data-deck]')).map(function (root) {
      return createDeck(root, opts);
    });
  }

  global.AkariFlashcards = { createDeck: createDeck, mountAll: mountAll };
  if (typeof module !== 'undefined' && module.exports) {
    module.exports = { createDeck: createDeck, mountAll: mountAll };
  }
  if (global.document) mountAll(global.document);
})(typeof window !== 'undefined' ? window : globalThis);
