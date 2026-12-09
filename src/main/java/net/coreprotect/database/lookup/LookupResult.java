package net.coreprotect.database.lookup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.bukkit.inventory.ItemStack;

import net.coreprotect.utility.Chat;

public final class LookupResult {
    private final List<String> messages = new ArrayList<>();
    private final List<ItemStack> items = new ArrayList<>();

    void add(String message) {
        add(message, null);
    }

    void add(String message, ItemStack item) {
        if (message != null) {
            messages.add(message);
            items.add(item);
        }
    }

    public List<String> messages() {
        return Collections.unmodifiableList(messages);
    }

    List<String> textMessages() {
        List<String> textMessages = new ArrayList<>(messages.size());
        for (String message : messages) {
            textMessages.add(message.replace(Chat.COMPONENT_TAG_OPEN + Chat.COMPONENT_ITEM + "|", Chat.COMPONENT_TAG_OPEN + Chat.COMPONENT_POPUP + "|"));
        }
        return textMessages;
    }

    public ItemStack itemAt(int index) {
        return items.get(index);
    }
}
