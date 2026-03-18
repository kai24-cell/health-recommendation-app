// ページが読み込まれたら実行する設定
document.addEventListener('DOMContentLoaded', () => {
    
    // 診断画面のカード（concern-card）をすべて取得
    const cards = document.querySelectorAll('.concern-card');

    // それぞれのカードにクリックされたときの動きを追加
    cards.forEach(card => {
        card.addEventListener('click', () => {
            // クリックするたびに、緑色の枠線（activeクラス）を付け外しする
            card.classList.toggle('active');
        });
    });

});