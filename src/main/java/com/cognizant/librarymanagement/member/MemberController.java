package com.cognizant.librarymanagement.member;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public String memberDashboard() {
        return "members/member-dashboard";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("member", new Member());
        return "members/register-member";
    }

    @PostMapping("/save")
    public String registerMember(@ModelAttribute Member member) {
        memberService.registerMember(member);
        return "redirect:/members/list";
    }

    @GetMapping("/list")
    public String memberList(Model model) {
        model.addAttribute("members", memberService.getAllMembers());
        return "members/member-list";
    }

    @GetMapping("/update")
    public String updatePage(Model model) {
        model.addAttribute("member", new Member());
        return "members/update-member";
    }

    @PostMapping("/update")
    public String updateMember(@ModelAttribute Member member) {
        memberService.updateMember(member.getMemberId(), member);
        return "redirect:/members/list";
    }

    @GetMapping("/details")
    public String detailsPage() {
        return "members/member-details";
    }

    @PostMapping("/details")
    public String getMemberDetails(@RequestParam Integer memberId, Model model) {
        model.addAttribute("member", memberService.getMemberDetails(memberId));
        return "members/member-details";
    }
}
