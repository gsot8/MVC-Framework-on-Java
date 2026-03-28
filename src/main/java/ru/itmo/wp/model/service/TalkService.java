package ru.itmo.wp.model.service;

import ru.itmo.wp.model.domain.Talk;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.repository.TalkRepository;
import ru.itmo.wp.model.repository.UserRepository;
import ru.itmo.wp.model.repository.impl.TalkRepositoryImpl;
import ru.itmo.wp.model.repository.impl.UserRepositoryImpl;

import java.util.*;

public class TalkService {
    TalkRepository talkRepository = new TalkRepositoryImpl();
    UserRepository userRepository = new UserRepositoryImpl();

    public void save(Talk talk){
        talkRepository.save(talk);
    }

    public void validateTalk(long sourceUserId, long targetUserId,String text) throws ValidationException {
        if (text.length() > 1000){
            throw new ValidationException("Too much text in one message");
        }
        if (text.isEmpty()){
            throw new ValidationException("empty message");
        }
        Talk talk = new Talk();
        talk.setSourceUserId(sourceUserId);
        talk.setTargetUserId(targetUserId);
        talk.setText(text.trim());
        save(talk);

    }

    public List<Talk> findTalksWithUsers(long userId) {
        return talkRepository.findByUserId(userId);
    }

    public List<TalkView> findTalksForView(long userId, List<User> allUsers) {
        List<Talk> talks = talkRepository.findByUserId(userId);
        Map<Long, String> loginMap = new HashMap<>();
        for (User user : allUsers) {
            loginMap.put(user.getId(), user.getLogin());
        }

        List<TalkView> result = new ArrayList<>();
        for (Talk talk : talks) {
            TalkView view = new TalkView();
            view.setId(talk.getId());
            view.setSourceUserLogin(loginMap.get(talk.getSourceUserId()));
            view.setTargetUserLogin(loginMap.get(talk.getTargetUserId()));
            view.setText(talk.getText());
            view.setCreationTime(talk.getCreationTime());
            result.add(view);
        }

        return result;
    }

    public static class TalkView {
        private long id;
        private String sourceUserLogin;
        private String targetUserLogin;
        private String text;
        private Date creationTime;

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }
        public String getSourceUserLogin() { return sourceUserLogin; }
        public void setSourceUserLogin(String sourceUserLogin) { this.sourceUserLogin = sourceUserLogin; }
        public String getTargetUserLogin() { return targetUserLogin; }
        public void setTargetUserLogin(String targetUserLogin) { this.targetUserLogin = targetUserLogin; }
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public Date getCreationTime() { return creationTime; }
        public void setCreationTime(Date creationTime) { this.creationTime = creationTime; }
    }
}
