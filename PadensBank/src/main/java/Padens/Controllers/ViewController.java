package Padens.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ViewController {
  @RequestMapping("/")
  public String login() {
    return "views/Login.html";
  }

  @RequestMapping("/home")
  public String home() {
    return "views/Home.html";
  }

  @RequestMapping("/branch")
  public String branches() {
    return "views/Branches.html";
  }

  @RequestMapping("/statistics")
  public String statistics() {
    return "views/Statistics.html";
  }

  @RequestMapping("/info-service")
  public String infoService() {
    return "views/InfoAndService.html";
  }
}
