package org.example.microuserservice.grpc.clients;

import com.finflow.schemas.grpc.account.AccountServiceGrpc;
import com.finflow.schemas.grpc.account.CreateAccountRequest;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class AccountGrpcClient {

    @GrpcClient("account-service")
    private AccountServiceGrpc.AccountServiceBlockingStub accountStub;

    public void createAccount(UUID userId) {

        CreateAccountRequest request =
                CreateAccountRequest.newBuilder()
                        .setUserId(userId.toString())
                        .build();

        accountStub.createAccount(request);
    }
}
