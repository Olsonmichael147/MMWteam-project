package server;

public class Matchmaker {

    private static ClientHandler matchMakingHandler;

    /** The first client in the queue is blue and gets the opening turn. */
    public static synchronized void findMatch(ClientHandler clientHandler) {
        if (matchMakingHandler != null) {
            ClientHandler first = matchMakingHandler;
            ClientHandler second = clientHandler;
            first.opponent = second;
            second.opponent = first;

            first.status = "GAME";
            second.status = "GAME";
            first.isBluePlayer = true;
            second.isBluePlayer = false;
            first.isTurnOwner = true;
            second.isTurnOwner = false;

            first.sendMessage(new Message(MessageType.MATCH_FOUND, "BLUE:YOUR_TURN"));
            second.sendMessage(new Message(MessageType.MATCH_FOUND, "RED:WAIT"));
            matchMakingHandler = null;
        } else {
            matchMakingHandler = clientHandler;
            clientHandler.status = "QUEUE";
        }
    }

    /** Relays updates only from the player who currently owns the turn. */
    public static synchronized void forwardBoardUpdate(ClientHandler sender, Message message) {
        if (!"GAME".equals(sender.status) || !sender.isTurnOwner || sender.opponent == null) {
            return;
        }

        ClientHandler receiver = sender.opponent;
        sender.isTurnOwner = false;
        receiver.isTurnOwner = true;

        // Preserve stream order: receiver advances its local turn state and applies
        // the board snapshot before becoming able to act.
        receiver.sendMessage(message);
        receiver.sendMessage(new Message(MessageType.TURN_STARTED, ""));
    }
}
