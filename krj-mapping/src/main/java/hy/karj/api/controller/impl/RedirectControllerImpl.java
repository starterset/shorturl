package hy.karj.api.controller.impl;

import hy.karj.api.controller.RedirectController;
import hy.karj.api.service.RedirectService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class RedirectControllerImpl implements RedirectController {

    RedirectService redirectService;

    public RedirectControllerImpl(RedirectService redirectService) {
        this.redirectService = redirectService;
    }

    @Override
    public RedirectView redirectToOriginalUrl(String shortCode) {
        String originalUrl = redirectService.retrieveOriginalUrl(shortCode);
        var redirectView = new RedirectView();
        redirectView.setUrl(originalUrl);
        return redirectView;
    }
}
