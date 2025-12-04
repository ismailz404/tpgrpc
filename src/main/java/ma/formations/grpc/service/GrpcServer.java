package ma.formations.grpc.service;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import ma.formations.grpc.service.CalculatorService;

public class GrpcServer {
    public static void main(String[] args) throws Exception {
        Server grpcServer = ServerBuilder.forPort(9999)
                .addService(new CalculatorService())
                .build();

        grpcServer.start();
        System.out.println("Serveur gRPC démarré sur le port 9999");
        grpcServer.awaitTermination();
    }
}
