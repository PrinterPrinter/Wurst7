package net.wurstclient.hacks;

import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.wurstclient.Category;
import net.wurstclient.SearchTags;
import net.wurstclient.events.PacketOutputListener;
import net.wurstclient.hack.Hack;

@SearchTags({"xcarry", "x carry", "extra inventory"})
public final class XCarryHack extends Hack implements PacketOutputListener
{
	public XCarryHack()
	{
		super("XCarry");
		setCategory(Category.ITEMS);
	}
	
	@Override
	protected void onEnable()
	{
		EVENTS.add(PacketOutputListener.class, this);
	}
	
	@Override
	protected void onDisable()
	{
		EVENTS.remove(PacketOutputListener.class, this);
		
		// tell the server the inventory was closed so items are returned
		if(MC.player != null && MC.getConnection() != null)
			MC.getConnection().send(new ServerboundContainerClosePacket(
				MC.player.inventoryMenu.containerId));
	}
	
	@Override
	public void onSentPacket(PacketOutputEvent event)
	{
		if(!(event.getPacket() instanceof ServerboundContainerClosePacket packet))
			return;
		
		// containerId 0 = player inventory (2x2 crafting grid)
		if(packet.getContainerId() == 0)
			event.cancel();
	}
}
