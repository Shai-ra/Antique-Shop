<% request.setAttribute("pageTitle", "About Us"); %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="about-hero">
    <div class="hero-overlay-bg"></div>
    <h1 class="about-title">About Us</h1>
    <div class="arch-container">
        <img src="<%= ctx %>/assets/images/about_colosseum.png" alt="Colosseum Arch" class="arch-img">
    </div>
</div>

<section class="about-content">
    <div class="history-section">
        <h2 class="ornate-title">Our History</h2>
        
        <div class="history-layout">
            <div class="history-top-row">
                <img src="<%= ctx %>/assets/images/about_people.png" alt="Our Founders" class="img-small-left">
                <div class="text-block">
                    <p>Mémoire Antique began with two curators and a simple goal: to provide outstanding treasures of the ancient world. Since then, we have expanded across continents, but we still believe that the best stories start with dedicated, knowledgeable, and above all, passionate people who want to share their heritage and culture with you. Our team has grown, and now it includes experts who not only know their history but also genuinely love them.</p>
                </div>
            </div>
            
            <div class="history-mid-row">
                <p>We also strive to curate unique collections that allow our guests to discover hidden gems that are off the beaten path. We believe that history is not just about visiting landmarks but also about immersing oneself in the culture, traditions, and daily life of the eras. Each of our artifacts offers the opportunity not only to see but also to feel the spirit of the past, learn about its history from firsthand accounts, and taste authentic local culture.</p>
            </div>
            
            <div class="history-bottom-row">
                <div class="bust-wrap">
                    <img src="<%= ctx %>/assets/images/about_bust.png" alt="Antique Bust" class="img-bust-left">
                </div>
                <div class="text-block-final">
                    <p>Since founding the gallery, we have gathered a team of passionate experts who help you connect with the stories, people, and cultures of antiquity. From Rome to Pompeii, from Florence to Venice—our team of local insiders will help you discover unique moments and experiences. We believe that every step is an opportunity to uncover something new and amazing.</p>
                    <p>So what are you waiting for? Join us on this exciting journey and discover the past as the locals see it. Take a step towards new experiences!</p>
                </div>
                <div class="large-img-wrap">
                    <img src="<%= ctx %>/assets/images/about_people.png" alt="Joyful Moments" class="img-large-right">
                </div>
            </div>
        </div>
    </div>
    
    <div class="about-tagline">
        <div class="tagline-wrap">
            <span class="tagline-main">Don't Take Just Any Tour</span>
            <span class="tagline-sub">Take Walks with Mémoire</span>
        </div>
    </div>
</section>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
