/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.hacks;

import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.wurstclient.Category;
import net.wurstclient.SearchTags;
import net.wurstclient.events.PacketOutputListener;
import net.wurstclient.hack.Hack;

@SearchTags({"x carry", "extra inventory", "crafting grid"})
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
		
		// Tell the server the inventory was closed so it returns the items.
		if(MC.player != null && MC.getConnection() != null)
			MC.getConnection().send(new ServerboundContainerClosePacket(
				MC.player.inventoryMenu.containerId));
	}
	
	@Override
	public void onSentPacket(PacketOutputEvent event)
	{
		if(!(event.getPacket() instanceof ServerboundContainerClosePacket))
			return;
		
		if(MC.player == null)
			return;
		
		// Only block closing the player's own inventory (2x2 crafting grid).
		if(MC.player.containerMenu == MC.player.inventoryMenu)
			event.cancel();
	}
}
