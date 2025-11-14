package in.saasvantage.mf_screener.controller;

import in.saasvantage.mf_screener.entity.Scheme;
import in.saasvantage.mf_screener.repository.SchemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FundController {

    @Autowired
    private SchemeRepository schemeRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/schemes")
    public String getSchemes(@RequestParam String category,
                             @RequestParam(required = false, defaultValue = "none") String sort,
                             Model model) {

        List<Scheme> schemes;

        switch (sort) {
            case "1yrAsc":
                schemes = schemeRepository.findByCategoryCodeOrderByOneYearReturnAsc(category);
                break;
            case "1yrDesc":
                schemes = schemeRepository.findByCategoryCodeOrderByOneYearReturnDesc(category);
                break;
            default:
                schemes = schemeRepository.findByCategoryCode(category);
                break;
        }

        model.addAttribute("schemes", schemes);
        return "scheme-table :: schemeTable";
    }
}

