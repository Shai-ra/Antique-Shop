<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
    </main>
    <footer class="site-footer">
        <div class="footer-logo-wrap">
            <img src="<%= ctx %>/assets/images/logo_user.png" alt="Mémoire Antique Logo" class="footer-overlap-logo">
        </div>
        
        <div class="footer-top-nav">
            <a href="<%= ctx %>/about">About Us</a>
            <span class="footer-sep">|</span>
            <a href="<%= ctx %>/shop">Collection</a>
            <span class="footer-sep">|</span>
            <a href="<%= ctx %>/contact">Consultations</a>
            <span class="footer-sep">|</span>
            <a href="<%= ctx %>/home">The Gallery</a>
            <span class="footer-sep">|</span>
            <a href="<%= ctx %>/faq">FAQ</a>
        </div>
        
        <div class="footer-content-grid">
            <div class="footer-info-col">
                <h3>Contact</h3>
                <p>977.01.4412345</p>
                <p><a href="mailto:support@memoireantique.com">support@memoireantique.com</a></p>
                <p>Kathmandu, Nepal</p>
            </div>
            
            <div class="footer-v-line"></div>
            
            <div class="footer-info-col">
                <h3>Hours</h3>
                <p><em>*by appointment only</em></p>
                <p>Mon - Fri | 11AM - 5PM</p>
                <p>Sat | 11AM - 7PM</p>
                <p>Closed Sunday</p>
            </div>
            
            <div class="footer-v-line"></div>
            
            <div class="footer-info-col">
                <h3>Information</h3>
                <nav class="footer-sub-nav">
                    <a href="<%= ctx %>/contact">Contact Us</a>
                    <a href="<%= ctx %>/shop">Browse Collections</a>
                    <a href="<%= ctx %>/terms">Terms & Conditions</a>
                    <a href="<%= ctx %>/privacy">Privacy Policy</a>
                </nav>
            </div>
        </div>
        
        <div class="footer-connect-area">
            <div class="footer-social-wrap">
                <span class="footer-script">Let's connect</span>
                <div class="footer-social-icons">
                    <a href="#" title="Facebook">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M18 2h-3a5 5 0 0 0-5 5v3H7v4h3v8h4v-8h3l1-4h-4V7a1 1 0 0 1 1-1h3z"></path></svg>
                    </a>
                    <a href="#" title="Instagram">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="2" y="2" width="20" height="20" rx="5" ry="5"></rect><path d="M16 11.37A4 4 0 1 1 12.63 8 4 4 0 0 1 16 11.37z"></path><line x1="17.5" y1="6.5" x2="17.51" y2="6.5"></line></svg>
                    </a>
                    <a href="#" title="Pinterest">
                        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="22" y1="2" x2="11" y2="13"></line><polygon points="22 2 15 22 11 13 2 9 22 2"></polygon></svg>
                    </a>
                </div>
            </div>
            
            <div class="footer-v-line short"></div>
            
            <div class="footer-newsletter-wrap">
                <label>Stay in the know with Mémoire Antique:</label>
                <div class="footer-input-group">
                    <input type="email" placeholder="Email Address">
                    <button type="submit">&rarr;</button>
                </div>
            </div>
        </div>
        
        <div class="footer-copyright">
            <p>&copy; 2024 Mémoire Antique. All Rights Reserved.</p>
        </div>
    </footer>
</body>
</html>
