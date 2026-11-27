package com.penguinmod.client;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Animates the tamed penguin parts built by {@link TamedPenguinParts}.
 * Same movement as the plain penguin (head look, waddle, flipper flap, steps, tail wiggle);
 * every angle is added on top of the part's own starting pose.
 */
final class TamedPenguinRig {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart flipperPos;
    private final ModelPart flipperNeg;
    private final ModelPart tail;
    private final ModelPart footPos;
    private final ModelPart footNeg;

    TamedPenguinRig(ModelPart modelRoot) {
        this.root = modelRoot.getChild("tamed");
        this.body = this.root.getChild("t_body");
        this.head = this.body.getChild("t_head");
        this.flipperPos = this.body.getChild("t_flipper_pos");
        this.flipperNeg = this.body.getChild("t_flipper_neg");
        this.tail = this.body.getChild("t_tail");
        this.footPos = this.root.getChild("t_foot_pos");
        this.footNeg = this.root.getChild("t_foot_neg");
    }

    void setVisible(boolean visible) {
        this.root.visible = visible;
    }

    /** Called after the model has reset every part to its starting pose. */
    void animate(PenguinRenderState state) {
        float walk = state.walkAnimationPos * 0.6662F;
        float amount = state.walkAnimationSpeed;

        // head follows where the penguin looks
        this.head.yRot += state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;

        // waddle: upper body rocks side to side while walking
        this.body.zRot += Mth.cos(walk) * 0.12F * amount;

        // flippers: gentle idle sway + flap while walking
        float flap = Mth.cos(state.ageInTicks * 0.09F) * 0.04F + Math.abs(Mth.cos(walk)) * 0.35F * amount;
        this.flipperPos.zRot += flap;
        this.flipperNeg.zRot -= flap;

        // feet step alternately
        this.footPos.xRot += Mth.cos(walk) * 0.9F * amount;
        this.footNeg.xRot += Mth.cos(walk + Mth.PI) * 0.9F * amount;

        // tail wiggle
        this.tail.yRot += Mth.cos(walk) * 0.2F * amount;
    }
}
