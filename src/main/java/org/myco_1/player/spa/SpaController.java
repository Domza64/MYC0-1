package org.myco_1.player.spa;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Profile("prod")
public class SpaController {
    public static final String[] PUBLIC_ROUTES = {
            "/",
            "/index.html",
            "/assets/**",
            "/static/**",
            "/icons/**",
            "/favicon.png",
            "/service-worker.js",
            "/manifest.json"
    };

    @GetMapping(value = {
            // Not nice but works for now, hope I remember to add new routes when I add them to react app :)
            "/library",
            "/playlists",
            "/playlists/*",
            "/folders",
            "/authors",
            "/authors/*",
            "/smart-playlists",
            "/albums",
            "/albums/*",
            "/queue",
            "/profile",
            "/settings",
    }, produces = "text/html")
    public String handleAppRoutes() {
        // This doesn't handle pages that are not found, but that's ok for now, not priority.
        // e.g. user goes to /settttings, if routing happens inside the app, a nice page not found error will be shown,
        // but if user refreshes the browser they actually get 404 error from spring, not SPA app that can nicely display it.
        return "forward:/index.html";
    }
}
