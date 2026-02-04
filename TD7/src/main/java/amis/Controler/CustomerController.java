package amis.Controler;

import java.util.List;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import amis.Entity.Customer;
import amis.Service.ServiceCustomer;
import amis.Service.ServiceLogin;

@Controller
public class CustomerController {

	@Autowired
	private ServiceCustomer customerService;
	
	@Autowired
	private ServiceLogin loginService;

	@RequestMapping(value = "/")
	public String showLoginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username, 
	                    @RequestParam String password, 
	                    HttpSession session, 
	                    Model model) {
		
		if (loginService.authenticate(username, password)) {
			session.setAttribute("loggedIn", true);
			session.setAttribute("username", username);
			return "redirect:/list";
		} else {
			model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
			return "login";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}

	@GetMapping("/new")
	public String newCustomerForm(Model model, HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return "redirect:/";
		}
		Customer customer = new Customer();
		model.addAttribute("customer", customer);
		return "debut";
	}

	@PostMapping(value = "/save")
	public String saveCustomer(@ModelAttribute("customer") Customer customer, HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return "redirect:/";
		}
		System.out.println(customer);
		customerService.sauve(customer);
		return "redirect:/list";
	}

	@GetMapping("/list")
	public ModelAndView listCustomers(HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return new ModelAndView("redirect:/");
		}
		List<Customer> listCustomer = customerService.findAll();
		ModelAndView mav = new ModelAndView("index");
		mav.addObject("listCustomer", listCustomer);
		mav.addObject("username", session.getAttribute("username"));
		return mav;
	}

	@GetMapping("/edit")
	public ModelAndView showEditForm(@RequestParam Long id, HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return new ModelAndView("redirect:/");
		}
		ModelAndView mav = new ModelAndView("edit");
		Customer customer = customerService.get(id);
		mav.addObject("customer", customer);
		return mav;
	}

	@PostMapping("/update")
	public String updateCustomer(@ModelAttribute("customer") Customer customer, HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return "redirect:/";
		}
		customerService.sauve(customer);
		return "redirect:/list";
	}

	@GetMapping("/delete")
	public String deleteCustomer(@RequestParam Long id, HttpSession session) {
		if (session.getAttribute("loggedIn") == null) {
			return "redirect:/";
		}
		customerService.delete(id);
		return "redirect:/list";
	}
}