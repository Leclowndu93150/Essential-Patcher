package com.leclowndu93150.essentialpatcher.mixin.telemetry;

import com.leclowndu93150.essentialpatcher.config.PatcherConfig;
import gg.essential.connectionmanager.common.packet.telemetry.ClientTelemetryPacket;
import gg.essential.network.connectionmanager.telemetry.TelemetryManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = TelemetryManager.class, targets = "gg.essential.network.connectionmanager.telemetry.TelemetryManagerImpl", remap = false)
public class TelemetryManagerMixin {

    @Inject(method = "enqueue", at = @At("HEAD"), cancellable = true)
    private void onEnqueue(ClientTelemetryPacket packet, CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "queueHardwareTelemetry", at = @At("HEAD"), cancellable = true)
    private void onQueueHardware(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "sendInitialAutoUpdateState", at = @At("HEAD"), cancellable = true)
    private void onSendInitialAutoUpdateState(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "setupAutoUpdateTracking", at = @At("HEAD"), cancellable = true)
    private void onSetupAutoUpdateTracking(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "sendAutoUpdateTelemetry", at = @At("HEAD"), cancellable = true)
    private void onSendAutoUpdate(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "sendDisplayData", at = @At("HEAD"), cancellable = true)
    private void onSendDisplay(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "clientActionPerformed(Lgg/essential/network/connectionmanager/telemetry/TelemetryManager$Actions;)V", at = @At("HEAD"), cancellable = true)
    private void onClientAction(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }

    @Inject(method = "clientActionPerformed(Lgg/essential/network/connectionmanager/telemetry/TelemetryManager$Actions;Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
    private void onClientActionWithData(CallbackInfo ci) {
        if (PatcherConfig.get().disableTelemetry) {
            ci.cancel();
        }
    }
}
