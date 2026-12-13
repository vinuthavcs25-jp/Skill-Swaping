package com.skillswap.controller;
import com.skillswap.model.*;
import com.skillswap.repo.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.security.Principal;
@Controller
public class WebController {
 private final UserRepository users; private final OfferRepository offers; private final RequestRepository requests; private final PasswordEncoder encoder;
 public WebController(UserRepository u,OfferRepository o,RequestRepository r,PasswordEncoder e){users=u;offers=o;requests=r;encoder=e;}
 @GetMapping("/") public String home(Model m){m.addAttribute("offers",offers.findAllByOrderByCreatedAtDesc().stream().limit(6).toList());m.addAttribute("members",users.count());return "index";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String register(){return "register";}
 @PostMapping("/register") public String create(@RequestParam String fullName,@RequestParam String email,@RequestParam String password,RedirectAttributes ra){
  if(users.existsByEmail(email.trim().toLowerCase())){ra.addFlashAttribute("error","That email is already registered.");return "redirect:/register";}
  if(password.length()<8){ra.addFlashAttribute("error","Use a password with at least 8 characters.");return "redirect:/register";}
  AppUser u=new AppUser();u.setFullName(fullName.trim());u.setEmail(email.trim().toLowerCase());u.setPassword(encoder.encode(password));users.save(u);
  ra.addFlashAttribute("success","Account created! Please sign in.");return "redirect:/login";
 }
 @GetMapping("/dashboard") public String dashboard(Principal p,Model m){
  AppUser me=users.findByEmail(p.getName()).orElseThrow();m.addAttribute("me",me);
  m.addAttribute("offers",offers.findAllByOrderByCreatedAtDesc().stream().filter(o->!o.getOwner().getId().equals(me.getId())).limit(6).toList());
  m.addAttribute("myOffers",offers.findByOwnerEmailOrderByCreatedAtDesc(p.getName()));
  m.addAttribute("incoming",requests.findByOfferOwnerEmailOrderByCreatedAtDesc(p.getName()));
  m.addAttribute("outgoing",requests.findByRequesterEmailOrderByCreatedAtDesc(p.getName()));
  m.addAttribute("memberCount",users.count());m.addAttribute("offerCount",offers.count());return "dashboard";
 }
 @GetMapping("/discover") public String discover(@RequestParam(required=false) String q,Model m){
  m.addAttribute("offers",(q==null||q.isBlank())?offers.findAllByOrderByCreatedAtDesc():offers.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrderByCreatedAtDesc(q,q));m.addAttribute("q",q);return "discover";
 }
 @PostMapping("/offers") public String addOffer(Principal p,@RequestParam String title,@RequestParam String category,@RequestParam String level,@RequestParam String mode,@RequestParam(required=false) String exchangeFor,@RequestParam(required=false) String description,RedirectAttributes ra){
  SkillOffer o=new SkillOffer();o.setOwner(users.findByEmail(p.getName()).orElseThrow());o.setTitle(title.trim());o.setCategory(category);o.setLevel(level);o.setMode(mode);o.setExchangeFor(exchangeFor);o.setDescription(description);offers.save(o);ra.addFlashAttribute("success","Your skill offer is live!");return "redirect:/dashboard";
 }
 @PostMapping("/offers/{id}/request") public String request(Principal p,@PathVariable Long id,@RequestParam(required=false) String message,RedirectAttributes ra){
  SkillOffer o=offers.findById(id).orElseThrow();AppUser me=users.findByEmail(p.getName()).orElseThrow();
  if(o.getOwner().getId().equals(me.getId())){ra.addFlashAttribute("error","You cannot request your own offer.");return "redirect:/discover";}
  SkillRequest r=new SkillRequest();r.setRequester(me);r.setOffer(o);r.setMessage(message);requests.save(r);ra.addFlashAttribute("success","Request sent to "+o.getOwner().getFullName()+".");return "redirect:/discover";
 }
 @PostMapping("/requests/{id}/{decision}") public String decide(Principal p,@PathVariable Long id,@PathVariable String decision,RedirectAttributes ra){
  SkillRequest r=requests.findById(id).orElseThrow();
  if(!r.getOffer().getOwner().getEmail().equals(p.getName())) return "redirect:/dashboard";
  if(decision.equals("accept"))r.setStatus("ACCEPTED");else if(decision.equals("decline"))r.setStatus("DECLINED");requests.save(r);ra.addFlashAttribute("success","Request updated.");return "redirect:/dashboard";
 }
 @PostMapping("/profile") public String profile(Principal p,@RequestParam(required=false) String headline,@RequestParam(required=false) String location,@RequestParam(required=false) String interests,@RequestParam(required=false) String offeredSkills,@RequestParam(required=false) String learningGoals,RedirectAttributes ra){
  AppUser u=users.findByEmail(p.getName()).orElseThrow();u.setHeadline(headline);u.setLocation(location);u.setInterests(interests);u.setOfferedSkills(offeredSkills);u.setLearningGoals(learningGoals);users.save(u);ra.addFlashAttribute("success","Profile saved.");return "redirect:/dashboard";
 }
}
