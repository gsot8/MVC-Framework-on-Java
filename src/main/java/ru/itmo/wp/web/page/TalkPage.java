package ru.itmo.wp.web.page;

import ru.itmo.wp.model.domain.Talk;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.service.TalkService;
import ru.itmo.wp.model.service.UserService;
import ru.itmo.wp.web.exception.RedirectException;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TalkPage extends Page {
    private final TalkService talkService = new TalkService();
    private final UserService userService = new UserService();
    List<User> usersWithTalk;



    @Override
    public void before(HttpServletRequest request, Map<String, Object> view) {
        super.before(request, view);

        if (getUser() == null) {
            System.out.println("ya tut");
            setMessage("You need to log in to access talks");
            throw new RedirectException("/index");
        }

        List<User> users = userService.findAll();
        view.put("users", users);
        List<TalkService.TalkView> talks = talkService.findTalksForView(getUser().getId(), users);
        view.put("talks", talks);
    }

    public void send(HttpServletRequest request, Map<String, Object> view) throws ValidationException {
        String targetUserIdParam = request.getParameter("targetUser");
        String text = request.getParameter("text");

        if (targetUserIdParam == null || targetUserIdParam.isEmpty()) {
            throw new ValidationException("Target user is required");
        }

        try {
            long targetUserId = Long.parseLong(targetUserIdParam);
            talkService.validateTalk(((User) request.getSession().getAttribute("user")).getId(), targetUserId, text);
            request.getSession().setAttribute("message","Message sent successfully");
        } catch (NumberFormatException e) {
            throw new ValidationException("Invalid target user");
        }

        throw new RedirectException("/talk");
    }
}