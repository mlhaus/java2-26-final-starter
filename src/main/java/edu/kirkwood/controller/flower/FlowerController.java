package edu.kirkwood.controller.flower;

import com.google.gson.JsonParseException;
import edu.kirkwood.dao.DAOFactory;
import edu.kirkwood.dao.flower.FlowerDAO;
import edu.kirkwood.model.flower.FlowerData;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Locale;

@Controller
public class FlowerController {

    @GetMapping("/flowers")
    public String flowers(@RequestParam(required = false) String commonName, Model model) {
        if (commonName == null) {
            return "flowers";
        }
        commonName = commonName.trim();
        model.addAttribute("commonName", commonName);

        Object myDAO = DAOFactory.getMyDAO();
        FlowerDAO flowerDAO = (FlowerDAO) myDAO;
        
        try {
            // After completing part 1, change List<String> to List<FlowerData>
            List<String> flowers = flowerDAO.search(commonName);
            model.addAttribute("flowers", flowers);
        } catch (IllegalStateException | JsonParseException ex) {
            model.addAttribute("error", "Flowers could not be loaded. Please try again later.");
        }

        return "flowers";
    }

}
