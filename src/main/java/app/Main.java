package app;

import home.socket.Client;

import javax.swing.*;
import java.io.IOException;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        AppBuilder appBuilder = new AppBuilder();
        Client client = new Client(new Socket("localhost", 5000));
        JFrame application = appBuilder
                .addLoginView()
                .addRegisterView()
                .addConfirmEmailView()
                .addForgotPasswordView()
                .addResetPasswordView()
                .addHomeView()
                .addBattleView(client)
                .addStartGameUseCase(client)
                .addLoginUseCase()
                .addForgotPasswordUseCase()
                .addResetPasswordUseCase()
                .addEnterQueueUseCase()
                .addRegisterUseCase()
                .addConfirmEmailUseCase()
                .addResetPasswordUseCase()
                .addForgotPasswordUseCase()
                .build();

        application.setSize(1000, 1000);
        application.setLocationRelativeTo(null);
        application.setVisible(true);

    }
}
