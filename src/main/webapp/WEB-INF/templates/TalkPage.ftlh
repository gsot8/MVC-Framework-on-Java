<#import "commons.ftlh" as c>

<@c.page>
    <div class="form-box">
        <div class="header">Send Message</div>
        <div class="body">
            <form method="post" action="">
                <input type="hidden" name="action" value="send"/>
                <div class="field">
                    <div class="name">
                        <label for="targetUser">To User</label>
                    </div>
                    <div class="value">
                        <select id="targetUser" name="targetUser" required>
                            <option value="">-- Select User --</option>
                            <#list users as otherUser>
                                <#if otherUser.id != user.id>
                                    <option value="${otherUser.id}">${otherUser.login}</option>
                                </#if>
                            </#list>
                        </select>
                    </div>
                </div>
                <div class="field">
                    <div class="name">
                        <label for="text">Message</label>
                    </div>
                    <div class="value">
                        <textarea id="text" name="text" rows="4" placeholder="Enter your message..." required></textarea>
                    </div>
                </div>
                <#if error??>
                    <div class="error">
                        ${error!}
                    </div>
                </#if>
                <div class="button-field">
                    <input type="submit" value="Send">
                </div>
            </form>
        </div>
    </div>

    <#if talks?has_content>
    <div class="datatable">
        <div class="caption">Your Messages</div>
        <table>
            <thead>
                <tr>
                    <th>From</th>
                    <th>To</th>
                    <th>Text</th>
                    <th>When</th>
                </tr>
            </thead>
            <tbody>
                <#list talks as talk>
                    <tr>
                        <td>${talk.sourceUserLogin}</td>
                        <td>${talk.targetUserLogin}</td>
                        <td>${talk.text}</td>
                        <td>${talk.creationTime?string('dd.MM.yyyy HH:mm')}</td>
                    </tr>
                </#list>
            </tbody>
        </table>
    </div>
    <#else>
        <div class="message">No messages yet</div>
    </#if>
</@c.page>