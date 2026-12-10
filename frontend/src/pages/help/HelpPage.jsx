import PublicHeader from "../../components/layout/PublicHeader";
import PublicBottomNav from "../../components/layout/PublicBottomNav";

import "./HelpPage.css";

export default function HelpPage({ publicPage = false }) {
    return (
        <div className={`help-page ${publicPage ? "help-page--public" : "help-page--private"}`}>
            {publicPage && <PublicHeader />}

            <main className="help-page__main">
                <iframe
                    className="help-page__frame"
                    src="/ayuda/AlzheCare%20-%20Centro%20de%20ayuda.html"
                    title="Centro de ayuda AlzheCare"
                />
            </main>

            {publicPage && <PublicBottomNav />}
        </div>
    );
}