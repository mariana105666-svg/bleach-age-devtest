package radon.bleach_age.client.renderer;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import radon.bleach_age.BleachAge;
import radon.bleach_age.entity.HollowEntity;

public class HollowRenderer extends MobRenderer<HollowEntity, HumanoidModel<HollowEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(BleachAge.MODID, "textures/entity/hollow.png");

    public HollowRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(HollowEntity entity) {
        return TEXTURE;
    }
}
