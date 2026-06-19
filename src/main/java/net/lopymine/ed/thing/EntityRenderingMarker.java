package net.lopymine.ed.thing;

import lombok.*;
import net.lopymine.dl.thing.RenderingMarker;

@Setter
@Getter
public class EntityRenderingMarker {

	public static final ThreadLocal<RenderingMarker> RENDERING_ENTITY = ThreadLocal.withInitial(RenderingMarker::new);

	private boolean enabled;

}
