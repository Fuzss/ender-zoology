package fuzs.enderzoology.common.client;

import fuzs.enderzoology.common.client.handler.FovModifierHandler;
import fuzs.enderzoology.common.client.model.BabyModelTransform;
import fuzs.enderzoology.common.client.model.animal.owl.OwlModel;
import fuzs.enderzoology.common.client.model.geom.ModModelLayers;
import fuzs.enderzoology.common.client.renderer.entity.*;
import fuzs.enderzoology.common.init.ModEntityTypes;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.EntitySpectatorShadersContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.client.event.v1.entity.player.ComputeFovModifierCallback;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.SubmitArmWithItemCallback;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.animal.equine.AbstractEquineModel;
import net.minecraft.client.model.animal.feline.AdultOcelotModel;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.MeshTransformer;
import net.minecraft.client.model.monster.creeper.CreeperModel;
import net.minecraft.client.model.monster.enderman.EndermanModel;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.model.monster.witch.WitchModel;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.TntMinecartRenderer;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraft.resources.Identifier;

import java.util.Set;

public class EnderZoologyClient implements ClientModConstructor {
    private static final MeshTransformer BABY_TRANSFORMER = new BabyModelTransform(true,
            16.0F,
            0.0F,
            2.0F,
            2.0F,
            24.0F,
            Set.of("head"));

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        ComputeFovModifierCallback.EVENT.register(FovModifierHandler::onComputeFovModifier);
        SubmitArmWithItemCallback.EVENT.register(FovModifierHandler::onSubmitArmWithItem);
    }

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerEntityRenderer(ModEntityTypes.OWL_EGG_ENTITY_TYPE, ThrownItemRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.PRIMED_CHARGE_ENTITY_TYPE, TntRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.CONCUSSION_CREEPER_ENTITY_TYPE,
                ConcussionCreeperRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.INFESTED_ZOMBIE_ENTITY_TYPE, InfestedZombieRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.ENDERMINY_ENTITY_TYPE, EnderminyRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.DIRE_WOLF_ENTITY_TYPE, DireWolfRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.FALLEN_MOUNT_ENTITY_TYPE, FallenMountRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.WITHER_CAT_ENTITY_TYPE, WitherCatRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.WITHER_WITCH_ENTITY_TYPE, WitherWitchRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.OWL_ENTITY_TYPE, OwlRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.FALLEN_KNIGHT_ENTITY_TYPE, FallenKnightRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.ENDER_CHARGE_MINECART_ENTITY_TYPE,
                TntMinecartRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.CONFUSING_CHARGE_MINECART_ENTITY_TYPE,
                TntMinecartRenderer::new);
        context.registerEntityRenderer(ModEntityTypes.CONCUSSION_CHARGE_MINECART_ENTITY_TYPE,
                TntMinecartRenderer::new);
    }

    @Override
    public void onRegisterEntitySpectatorShaders(EntitySpectatorShadersContext context) {
        context.registerSpectatorShader(ModEntityTypes.CONCUSSION_CREEPER_ENTITY_TYPE.value(),
                Identifier.withDefaultNamespace("shaders/post/creeper.json"));
        context.registerSpectatorShader(ModEntityTypes.ENDERMINY_ENTITY_TYPE.value(),
                Identifier.withDefaultNamespace("shaders/post/invert.json"));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(ModModelLayers.OWL, OwlModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.OWL_EYES, OwlModel::createEyesLayer);
        context.registerLayerDefinition(ModModelLayers.OWL_BABY,
                () -> OwlModel.createBodyLayer().apply(OwlModel.BABY_TRANSFORMER));
        context.registerLayerDefinition(ModModelLayers.OWL_BABY_EYES,
                () -> OwlModel.createEyesLayer().apply(OwlModel.BABY_TRANSFORMER));
        context.registerLayerDefinition(ModModelLayers.FALLEN_KNIGHT, SkeletonModel::createBodyLayer);
        context.registerArmorDefinition(ModModelLayers.FALLEN_KNIGHT_ARMOR,
                () -> HumanoidModel.createArmorMeshSet(LayerDefinitions.INNER_ARMOR_DEFORMATION,
                                LayerDefinitions.OUTER_ARMOR_DEFORMATION)
                        .map((MeshDefinition meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 32)));
        context.registerLayerDefinition(ModModelLayers.INFESTED_ZOMBIE,
                () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64));
        context.registerArmorDefinition(ModModelLayers.INFESTED_ZOMBIE_ARMOR,
                () -> HumanoidModel.createArmorMeshSet(LayerDefinitions.INNER_ARMOR_DEFORMATION,
                                LayerDefinitions.OUTER_ARMOR_DEFORMATION)
                        .map((MeshDefinition meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 32)));
        context.registerLayerDefinition(ModModelLayers.INFESTED_ZOMBIE_BABY,
                () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64)
                        .apply(BABY_TRANSFORMER));
        context.registerArmorDefinition(ModModelLayers.INFESTED_ZOMBIE_BABY_ARMOR,
                () -> HumanoidModel.createArmorMeshSet(LayerDefinitions.INNER_ARMOR_DEFORMATION,
                                LayerDefinitions.OUTER_ARMOR_DEFORMATION)
                        .map((MeshDefinition meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 32)
                                .apply(BABY_TRANSFORMER)));
        context.registerLayerDefinition(ModModelLayers.ENDERMINY, EndermanModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.FALLEN_MOUNT,
                () -> LayerDefinition.create(AbstractEquineModel.createBodyMesh(CubeDeformation.NONE), 64, 64));
        context.registerLayerDefinition(ModModelLayers.FALLEN_MOUNT_ARMOR,
                () -> LayerDefinition.create(AbstractEquineModel.createBodyMesh(new CubeDeformation(0.1F)), 64, 64));
        context.registerLayerDefinition(ModModelLayers.FALLEN_MOUNT_BABY,
                () -> LayerDefinition.create(FallenMountRenderer.createBabyMesh(CubeDeformation.NONE), 64, 64));
        context.registerLayerDefinition(ModModelLayers.FALLEN_MOUNT_BABY_ARMOR,
                () -> LayerDefinition.create(FallenMountRenderer.createBabyMesh(new CubeDeformation(0.1F)), 64, 64));
        context.registerLayerDefinition(ModModelLayers.WITHER_CAT,
                () -> LayerDefinition.create(AdultOcelotModel.createBodyMesh(CubeDeformation.NONE), 64, 32));
        context.registerLayerDefinition(ModModelLayers.WITHER_WITCH, WitchModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.DIRE_WOLF,
                () -> LayerDefinition.create(AdultWolfModel.createBodyLayer(CubeDeformation.NONE), 64, 32)
                        .apply(MeshTransformer.scaling(1.2F)));
        context.registerLayerDefinition(ModModelLayers.DIRE_WOLF_BABY,
                () -> LayerDefinition.create(AdultWolfModel.createBodyLayer(CubeDeformation.NONE), 64, 32)
                        .apply(MeshTransformer.scaling(1.2F))
                        .apply(DireWolfRenderer.BABY_TRANSFORMER));
        context.registerLayerDefinition(ModModelLayers.CONCUSSION_CREEPER,
                () -> CreeperModel.createBodyLayer(CubeDeformation.NONE));
        context.registerLayerDefinition(ModModelLayers.CONCUSSION_CREEPER_ARMOR,
                () -> CreeperModel.createBodyLayer(new CubeDeformation(2.0F)));
    }
}
