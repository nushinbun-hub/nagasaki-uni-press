public class HeaderGenerator {

    public String generateHeader() {

        return """
<header>

    <script src="js/main.js" defer></script>

    <div class="header-top">

        <div class="logo">

            <a href="index.html">

                <img src="images/logo.png" alt="長崎大学新聞社">

            </a>

            <p class="since">Since 2025</p>

        </div>


        <!-- SNSリンク -->

        <div class="header-sns">

    <a href="https://www.instagram.com/nu_shimbun/"
       target="_blank"
       rel="noopener noreferrer"
       aria-label="Instagram">

        <svg class="sns-icon instagram-icon"
             viewBox="0 0 24 24"
             aria-hidden="true">

            <rect x="3" y="3" width="18" height="18" rx="5"
                  fill="none"
                  stroke="currentColor"
                  stroke-width="2"/>

            <circle cx="12" cy="12" r="4"
                    fill="none"
                    stroke="currentColor"
                    stroke-width="2"/>

            <circle cx="17.5" cy="6.5" r="1"
                    fill="currentColor"/>

        </svg>

    </a>


    <a href="https://www.youtube.com/@新聞部長崎大学-nushin"
       target="_blank"
       rel="noopener noreferrer"
       aria-label="YouTube">

        <svg class="sns-icon youtube-icon"
             viewBox="0 0 24 24"
             aria-hidden="true">

            <path d="M21.5 7.2
                     C21.3 6.1 20.4 5.2 19.3 5
                     C17.3 4.5 12 4.5 12 4.5
                     C12 4.5 6.7 4.5 4.7 5
                     C3.6 5.2 2.7 6.1 2.5 7.2
                     C2 9.2 2 12 2 12
                     C2 12 2 14.8 2.5 16.8
                     C2.7 17.9 3.6 18.8 4.7 19
                     C6.7 19.5 12 19.5 12 19.5
                     C12 19.5 17.3 19.5 19.3 19
                     C20.4 18.8 21.3 17.9 21.5 16.8
                     C22 14.8 22 12 22 12
                     C22 12 22 9.2 21.5 7.2Z"
                  fill="currentColor"/>

            <path d="M10 9
                     L16 12
                     L10 15Z"
                  fill="white"/>

        </svg>

    </a>

</div>

        <div class="contact-button">

            <a href="https://docs.google.com/forms/d/e/1FAIpQLSf_7NpjjLGknbfyT5Wa0kTGRF0bew3L805VREwsJ7WrWUp6Mw/viewform?usp=header"
               target="_blank"
               rel="noopener noreferrer">

                <span>お問い合わせ</span>

            </a>

        </div>

        <div class="search-box">

            <span class="search-icon">🔍</span>

            <input
                type="text"
                id="searchInput"
                placeholder="記事を検索...">

        </div>

    </div>


    <div class="header-nav">

        <nav>

            <a href="index.html">ホーム</a>

            <div class="dropdown">

                <a href="news.html">ニュース</a>

                <div class="dropdown-content">

                    <a href="news-category.html">ニュース</a>

                    <a href="career.html">進学・就職</a>

                    <a href="exam.html">受験</a>

                    <a href="interview.html">インタビュー</a>

                    <a href="english.html">English</a>

                </div>

            </div>

            <a href="oshirase.html">お知らせ</a>

            <a href="about.html">新聞社について</a>

        </nav>

    </div>

</header>
""";

    }

}
