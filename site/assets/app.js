/* Akari Java v2 — interactions accessibles, sans réseau ni dépendance. */
(function () {
  'use strict';

  /* ---------- Menu mobile ---------- */
  var menuBtn = document.querySelector('.menu-btn');
  var sidebar = document.querySelector('.sidebar');
  var overlay = document.querySelector('.overlay');
  function closeMenu() {
    if (!sidebar) return;
    sidebar.classList.remove('open');
    if (overlay) overlay.classList.remove('show');
    if (menuBtn) menuBtn.setAttribute('aria-expanded', 'false');
  }
  function openMenu() {
    if (!sidebar) return;
    sidebar.classList.add('open');
    if (overlay) overlay.classList.add('show');
    if (menuBtn) menuBtn.setAttribute('aria-expanded', 'true');
  }
  if (menuBtn && sidebar) {
    menuBtn.addEventListener('click', function () {
      if (sidebar.classList.contains('open')) closeMenu(); else openMenu();
    });
    if (overlay) overlay.addEventListener('click', closeMenu);
    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape') closeMenu();
    });
    sidebar.querySelectorAll('a').forEach(function (a) {
      a.addEventListener('click', function () { if (window.innerWidth <= 980) closeMenu(); });
    });
  }

  /* ---------- Recherche dans la navigation ---------- */
  var navSearch = document.getElementById('nav-search');
  if (navSearch && sidebar) {
    var links = Array.prototype.slice.call(sidebar.querySelectorAll('.nav-group a'));
    var groups = Array.prototype.slice.call(sidebar.querySelectorAll('.nav-group'));
    var applyFilter = function () {
      var q = navSearch.value.trim().toLowerCase();
      links.forEach(function (a) {
        a.classList.toggle('is-hidden', q !== '' && a.textContent.toLowerCase().indexOf(q) === -1);
      });
      groups.forEach(function (g) {
        var any = Array.prototype.some.call(g.querySelectorAll('a'), function (a) {
          return !a.classList.contains('is-hidden');
        });
        g.classList.toggle('is-empty', !any);
      });
    };
    navSearch.addEventListener('input', applyFilter);
    navSearch.addEventListener('keydown', function (e) {
      if (e.key === 'Escape') { navSearch.value = ''; applyFilter(); }
    });
  }

  /* ---------- Barre de progression de lecture ---------- */
  var progress = document.querySelector('.read-progress span');
  if (progress) {
    var updateProgress = function () {
      var doc = document.documentElement;
      var max = doc.scrollHeight - window.innerHeight;
      var pct = max > 0 ? Math.min(100, Math.max(0, (window.scrollY / max) * 100)) : 0;
      progress.style.width = pct + '%';
    };
    window.addEventListener('scroll', updateProgress, { passive: true });
    window.addEventListener('resize', updateProgress);
    updateProgress();
  }

  /* ---------- Tableaux : conteneur défilable ---------- */
  document.querySelectorAll('.article table, .main table').forEach(function (table) {
    if (table.parentElement && table.parentElement.classList.contains('table-scroll')) return;
    var wrap = document.createElement('div');
    wrap.className = 'table-scroll';
    wrap.setAttribute('role', 'region');
    wrap.setAttribute('aria-label', 'Tableau défilable horizontalement');
    wrap.tabIndex = 0;
    table.parentNode.insertBefore(wrap, table);
    wrap.appendChild(table);
  });

  /* ---------- Boutons « Copier » sur les blocs de code ---------- */
  if (navigator.clipboard) {
    document.querySelectorAll('pre').forEach(function (pre) {
      var btn = document.createElement('button');
      btn.type = 'button';
      btn.className = 'code-copy';
      btn.textContent = 'Copier';
      btn.setAttribute('aria-label', 'Copier le code');
      btn.addEventListener('click', function () {
        var text = pre.querySelector('code') ? pre.querySelector('code').innerText : pre.innerText;
        navigator.clipboard.writeText(text).then(function () {
          btn.textContent = 'Copié';
          btn.classList.add('copied');
          setTimeout(function () { btn.textContent = 'Copier'; btn.classList.remove('copied'); }, 1600);
        }).catch(function () {
          btn.textContent = 'Impossible';
          setTimeout(function () { btn.textContent = 'Copier'; }, 1600);
        });
      });
      pre.appendChild(btn);
    });
  }

  /* ---------- Quiz ---------- */
  var quizQuestions = Array.prototype.slice.call(document.querySelectorAll('.quiz-q'));
  quizQuestions.forEach(function (q) {
    var answer = parseInt(q.getAttribute('data-answer'), 10);
    var fb = q.querySelector('.feedback');
    var choices = Array.prototype.slice.call(q.querySelectorAll('.choice'));
    var answered = false;
    choices.forEach(function (c, i) {
      c.setAttribute('aria-pressed', 'false');
      c.addEventListener('click', function () {
        if (answered) return;
        answered = true;
        var ok = i === answer;
        choices.forEach(function (c2, j) {
          c2.classList.add('disabled');
          c2.setAttribute('aria-pressed', j === i ? 'true' : 'false');
          if (j === answer) c2.classList.add('correct');
          else if (j === i) c2.classList.add('wrong');
        });
        var lead = ok ? 'Correct. ' : 'Incorrect. ';
        if (fb) {
          fb.className = 'feedback ' + (ok ? 'ok' : 'ko');
          fb.textContent = lead + (fb.getAttribute('data-explain') || '');
        }
        updateScore();
      });
    });
  });

  function updateScore() {
    var total = quizQuestions.length;
    if (!total) return;
    var good = document.querySelectorAll('.quiz-q .feedback.ok').length;
    var done = document.querySelectorAll('.quiz-q .feedback.ok, .quiz-q .feedback.ko').length;
    var el = document.getElementById('score');
    var bar = document.querySelector('.score-bar span');
    var result = document.getElementById('quiz-result');
    if (el) el.textContent = 'Score : ' + good + ' / ' + total + (done < total ? ' (' + done + ' répondue' + (done > 1 ? 's' : '') + ')' : ' — terminé');
    if (bar) bar.style.width = (total ? Math.round(100 * done / total) : 0) + '%';
    if (result && done === total) {
      var pct = Math.round(100 * good / total);
      result.textContent = 'Résultat final : ' + good + '/' + total + ' (' + pct + '%) — ' +
        (pct >= 80 ? 'Très bon niveau : vous pouvez passer aux TD.' :
         pct >= 60 ? 'Bonne base : relisez les encadrés manqués, puis refaites le quiz.' :
         'À consolider : reprenez les chapitres concernés avant de recommencer.');
    }
  }

  var reset = document.getElementById('quiz-reset');
  if (reset) {
    reset.addEventListener('click', function () {
      quizQuestions.forEach(function (q) {
        var fb = q.querySelector('.feedback');
        if (fb) {
          fb.className = 'feedback';
          fb.textContent = '';
        }
        q.querySelectorAll('.choice').forEach(function (c) {
          c.classList.remove('disabled', 'correct', 'wrong');
          c.setAttribute('aria-pressed', 'false');
        });
      });
      var result = document.getElementById('quiz-result');
      if (result) result.textContent = '';
      updateScore();
      var first = quizQuestions[0];
      if (first) first.scrollIntoView({ behavior: 'smooth', block: 'start' });
    });
  }

  /* ---------- Exercices : vérification de saisie ---------- */
  function normalize(s) {
    return s.normalize('NFD').replace(/[\u0300-\u036f]/g, '').toLowerCase().replace(/\s+/g, ' ').trim();
  }
  document.querySelectorAll('.check').forEach(function (check) {
    var inp = check.querySelector('input');
    if (!inp) return;
    var exo = check.closest('.exo') || document;
    var msg = exo.querySelector('.check-msg[data-for="' + inp.id + '"]') ||
              (inp.closest('.exo') || document).querySelector('.check-msg');
    var expected = (inp.getAttribute('data-answer') || '').split('|').map(normalize);
    var hint = inp.getAttribute('data-hint') || '';
    var send = function () {
      var val = normalize(inp.value);
      if (!val) {
        if (msg) { msg.className = 'check-msg ko'; msg.textContent = 'Saisissez une réponse avant de vérifier.'; }
        inp.focus();
        return;
      }
      var ok = expected.indexOf(val) !== -1;
      if (msg) {
        msg.className = 'check-msg ' + (ok ? 'ok' : 'ko');
        msg.textContent = ok ? 'Bonne réponse.' : ('Pas encore — indice : ' + hint);
      }
      inp.setAttribute('aria-invalid', ok ? 'false' : 'true');
    };
    inp.addEventListener('keydown', function (e) {
      if (e.key === 'Enter') { e.preventDefault(); send(); }
    });
    var b = check.querySelector('button');
    if (b) b.addEventListener('click', send);
  });
})();
