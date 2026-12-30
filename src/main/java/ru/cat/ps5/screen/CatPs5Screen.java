package ru.cat.ps5.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public final class CatPs5Screen extends Screen {
    private static final String[] GAMES = {"meadow", "ASTRO", "Гонки", "Приключения", "Minecraft"};
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    private int selected;
    private long started;
    private String overlayTitle;
    private String overlayBody;

    public CatPs5Screen() { super(Component.literal("CAT PS5")); }

    @Override protected void init() { started = System.currentTimeMillis(); }

    private int tile() { return Math.max(70, Math.min(112, (width - 112) / 6)); }
    private int gap() { return Math.max(12, Math.min(20, tile() / 6)); }
    private int left() { return (width - (tile() * 5 + gap() * 4)) / 2; }
    private int top() { return Math.max(105, Math.min(height - 164, height / 2 - tile() / 2 - 12)); }

    @Override public void render(GuiGraphics g, int mx, int my, float delta) {
        long now = System.currentTimeMillis();
        float pulse = (float)(0.5 + 0.5 * Math.sin((now - started) / 850.0));
        g.fillGradient(0, 0, width, height, 0xff070813, 0xff100b20);
        for (int i = 0; i < 7; i++) {
            int radius = (int)(Math.max(width, height) * (0.18 + i * 0.055));
            int alpha = Math.max(2, 15 - i * 2);
            circle(g, width / 8, height * 3 / 5, radius, (alpha << 24) | 0x7136d8);
        }
        circle(g, width * 4 / 5, height / 8, height * 2 / 5, 0x092e58a8);
        for (int i = 0; i < 150; i++) {
            int x = Math.floorMod(i * 193 + 37, Math.max(1, width));
            int y = Math.floorMod(i * 109 + 23, Math.max(1, height));
            int a = Math.max(35, Math.min(150, (int)(Math.sin(now / 520.0 + i * 1.7) * 34 + 70)));
            int s = i % 13 == 0 ? 2 : 1;
            g.fill(x, y, x + s, y + s, (a << 24) | 0xddd8ff);
        }

        drawHeader(g);
        label(g, 38, Math.max(78, height / 4 - 2), "ИГРЫ");
        int t = tile(), gap = gap(), x0 = left(), y0 = top();
        for (int i = 0; i < GAMES.length; i++) {
            int x = x0 + i * (t + gap);
            if (mx >= x - 5 && mx <= x + t + 5 && my >= y0 - 8 && my <= y0 + t + 36) selected = i;
            drawTile(g, x, y0, t, i, i == selected, pulse);
        }
        int textX = x0 + selected * (t + gap);
        String[] subs = {"Домашняя", "Космическое приключение", "Гонки", "Исследование", "Java Edition"};
        g.drawString(font, GAMES[selected], textX, y0 + t + 42, 0xfff7f5ff, false);
        g.drawString(font, subs[selected], textX, y0 + t + 57, 0xffb7a9e8, false);
        drawPanels(g);
        if (overlayTitle != null) drawOverlay(g);
        g.drawString(font, "✕ Выбрать", 30, height - 18, 0xffaaa6c1, false);
        g.drawString(font, "○ Назад", 118, height - 18, 0xffaaa6c1, false);
        g.drawString(font, "CAT PS5 MENU  •  FABRIC", width - 154, height - 18, 0xff77718c, false);
        super.render(g, mx, my, delta);
    }

    private void drawHeader(GuiGraphics g) {
        g.drawString(font, "CAT", 30, 24, 0xffc7a2ff, false);
        g.drawString(font, "PS5 MENU", 58, 24, 0xfff0eaff, false);
        nav(g, 30, 55, "Одиночная игра");
        nav(g, 172, 55, "Сетевая игра");
        int r = width - 30;
        g.drawString(font, LocalTime.now().format(CLOCK), r - 48, 24, 0xfff7f5ff, false);
        circle(g, r - 82, 29, 12, 0xff2866bd);
        circle(g, r - 82, 29, 8, 0xff5797ee);
        g.drawCenteredString(font, "P", r - 82, 23, 0xfff7f5ff);
        gear(g, r - 118, 29);
        g.drawString(font, "Профиль", r - 190, 24, 0xffaaa6c1, false);
        g.fill(24, 76, width - 24, 77, 0x273b3260);
    }

    private void nav(GuiGraphics g, int x, int y, String s) {
        rounded(g, x, y, x + font.width(s) + 22, y + 27, 9, 0x332b2940);
        g.drawString(font, s, x + 11, y + 9, 0xffd3cde3, false);
    }

    private void label(GuiGraphics g, int x, int y, String s) {
        g.drawString(font, s, x, y, 0xffb8b0d1, false);
        g.fill(x, y + 13, x + 28, y + 15, 0xff9560e9);
    }

    private void drawTile(GuiGraphics g, int x, int y, int s, int id, boolean active, float pulse) {
        if (active) {
            rounded(g, x - 7, y - 7, x + s + 7, y + s + 7, 17, 0x553f1c79);
            rounded(g, x - 4, y - 4, x + s + 4, y + s + 4, 15, 0xffb17aff);
            rounded(g, x - 2, y - 2, x + s + 2, y + s + 2, 13, 0xffe0c7ff);
        }
        int p = active ? 5 : 2, a = x + p, b = y + p, n = s - p * 2;
        int[] colors = {0xff335a4b, 0xff244d88, 0xff743b52, 0xff57417f, 0xff344a75};
        rounded(g, a, b, a + n, b + n, 11, colors[id]);
        if (id == 0) {
            g.fillGradient(a, b, a+n, b+n, 0xff254c3c, 0xff102b31);
            circle(g, a+n*3/4, b+n/4, n/7, 0xffffe8ad);
            for (int j=0;j<4;j++) g.fillGradient(a, b+n*(5+j)/10, a+n, b+n, 0xff416e59, 0xff152c3b);
            for (int j=0;j<5;j++) { int tx=a+n*(j+1)/6; g.fill(tx,b+n*3/5,tx+2,b+n*4/5,0xffb2d49a); }
        } else if (id == 1) {
            g.fillGradient(a,b,a+n,b+n,0xff225a9d,0xff172047);
            circle(g,a+n/2,b+n/2,n/4,0xfff3d9b8); circle(g,a+n/2,b+n/2,n/6,0xfff5f1e7);
            circle(g,a+n/2-n/12,b+n/2-n/18,Math.max(2,n/22),0xff222a54);
            circle(g,a+n/2+n/12,b+n/2-n/18,Math.max(2,n/22),0xff222a54);
        } else if (id == 2) {
            g.fillGradient(a,b,a+n,b+n,0xffa04b64,0xff302044);
            for(int j=0;j<5;j++) g.fill(a+4,b+n*(j+1)/6,a+n-4,b+n*(j+1)/6+1,0x66ffffff);
            rounded(g,a+n/5,b+n/2,a+n*4/5,b+n*3/4,5,0xffe9e9f4);
            circle(g,a+n/3,b+n*3/4,n/12,0xff171728); circle(g,a+n*2/3,b+n*3/4,n/12,0xff171728);
        } else if (id == 3) {
            g.fillGradient(a,b,a+n,b+n,0xff7754a5,0xff242044);
            circle(g,a+n/2,b+n/3,n/5,0xffd8c6ff);
            g.fill(a+n/2-2,b+n/2,a+n/2+3,b+n*4/5,0xffd8c6ff);
            for(int j=0;j<3;j++) g.fill(a+n/5+j*n/5,b+n*4/5,a+n/5+j*n/5+2,b+n-5,0xffb99af0);
        } else {
            g.fillGradient(a,b,a+n,b+n,0xff4c78a9,0xff192944);
            int block=Math.max(5,n/5);
            for(int row=0;row<3;row++) for(int col=0;col<3;col++) {
                int c=(row+col)%2==0?0xffa9c5d5:0xff5d879c;
                rounded(g,a+n/6+col*block,b+n/6+row*block,a+n/6+col*block+block-2,b+n/6+row*block+block-2,2,c);
            }
        }
        if(active) rounded(g,a,b+n-5,a+n,b+n,3,((0x22+(int)(pulse*22))<<24)|0x9d6aff);
    }

    private void drawPanels(GuiGraphics g) {
        int y=height-91, gap=12, pw=(width-60-gap*2)/3;
        String[] names={"Активность друзей","Сообщения","Друзья онлайн"};
        String[] desc={"Недавние игровые события","Здесь появятся уведомления","Пока никого нет в сети"};
        for(int i=0;i<3;i++) {
            int x=30+i*(pw+gap);
            rounded(g,x,y,x+pw,y+58,9,0x99302b46);
            g.fill(x+9,y+1,x+pw-9,y+2,0x887d61a8);
            g.drawString(font,names[i],x+13,y+12,0xffeee9fa,false);
            g.drawString(font,desc[i],x+13,y+32,0xffaaa3bf,false);
        }
    }

    private void drawOverlay(GuiGraphics g) {
        g.fill(0, 0, width, height, 0xb9000000);
        int w = Math.min(520, width - 48), h = 210;
        int x = (width - w) / 2, y = (height - h) / 2;
        rounded(g, x, y, x + w, y + h, 16, 0xff211b32);
        rounded(g, x + 1, y + 1, x + w - 1, y + 3, 8, 0xffa77aff);
        g.drawString(font, overlayTitle, x + 24, y + 24, 0xfff4edff, false);
        String[] lines = overlayBody.split("\\n");
        for (int i = 0; i < lines.length; i++) {
            g.drawString(font, lines[i], x + 24, y + 66 + i * 19, 0xffc7bfd9, false);
        }
        rounded(g, x + w - 112, y + h - 43, x + w - 24, y + h - 16, 8, 0xff7048a9);
        g.drawCenteredString(font, "Закрыть", x + w - 68, y + h - 34, 0xffffffff);
    }

    private void showOverlay(String title, String body) {
        overlayTitle = title;
        overlayBody = body;
    }

    private void gear(GuiGraphics g,int x,int y) {
        circle(g,x,y,7,0xffd5c9f4); circle(g,x,y,3,0xff171326);
        for(int i=0;i<8;i++){ double a=Math.PI*i/4; int px=x+(int)(Math.cos(a)*8), py=y+(int)(Math.sin(a)*8); g.fill(px-1,py-1,px+2,py+2,0xffd5c9f4); }
    }

    private void rounded(GuiGraphics g,int x1,int y1,int x2,int y2,int r,int color) {
        int radius=Math.max(0,Math.min(r,Math.min((x2-x1)/2,(y2-y1)/2)));
        for(int y=y1;y<y2;y++) {
            int inset=0;
            if(y<y1+radius){ double d=radius-(y-y1)-0.5; inset=radius-(int)Math.sqrt(Math.max(0,radius*radius-d*d)); }
            else if(y>=y2-radius){ double d=radius-(y2-y)-0.5; inset=radius-(int)Math.sqrt(Math.max(0,radius*radius-d*d)); }
            if(x1+inset<x2-inset) g.fill(x1+inset,y,x2-inset,y+1,color);
        }
    }

    private void circle(GuiGraphics g,int cx,int cy,int r,int color) {
        if(r<=0)return;
        for(int y=-r;y<=r;y++){ int half=(int)Math.sqrt(Math.max(0,r*r-y*y)); g.fill(cx-half,cy+y,cx+half+1,cy+y+1,color); }
    }

    @Override public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
        double mx = click.x();
        double my = click.y();
        if(click.button()!=0)return super.mouseClicked(click,doubled);
        if (overlayTitle != null) {
            overlayTitle = null;
            overlayBody = null;
            return true;
        }
        int t=tile(), gap=gap(), x0=left(), y0=top();
        for(int i=0;i<GAMES.length;i++){
            int x=x0+i*(t+gap);
            if(mx>=x-5&&mx<=x+t+5&&my>=y0-8&&my<=y0+t+36){selected=i;openSelected();return true;}
        }
        if(my>=52&&my<=84){
            if(mx<160)this.minecraft.setScreen(new SelectWorldScreen(this));
            else if(mx<300)this.minecraft.setScreen(new JoinMultiplayerScreen(this));
            return true;
        }
        if(my>=12&&my<=48) {
            if(mx>=width-135&&mx<=width-100) {
                this.minecraft.setScreen(new OptionsScreen(this,this.minecraft.options));
                return true;
            }
            if(mx>=width-240&&mx<=width-60) {
                String player = this.minecraft.getUser().getName();
                showOverlay("Профиль игрока", "Аккаунт Minecraft: " + player + "\\nЛокальный профиль активен.\\nВход в PlayStation Network не поддерживается Minecraft.");
                return true;
            }
        }
        int panelY=height-91, panelGap=12, panelW=(width-60-panelGap*2)/3;
        if(my>=panelY&&my<=panelY+58) {
            int index=(int)((mx-30)/(panelW+panelGap));
            if(index>=0&&index<3) {
                if(index==0) showOverlay("Активность друзей", "Лента активности PSN недоступна в Minecraft.\\nЗдесь не отображаются выдуманные события.");
                else if(index==1) showOverlay("Сообщения", "Встроенные сообщения PlayStation не подключены.\\nЧат Minecraft доступен внутри игры на сервере.");
                else showOverlay("Друзья онлайн", "Список друзей PSN недоступен без интеграции Sony.\\nСетевая игра Minecraft открывается через верхнее меню.");
                return true;
            }
        }
        return true;
    }

    private void openSelected() {
        if(selected==1||selected==2)this.minecraft.setScreen(new JoinMultiplayerScreen(this));
        else this.minecraft.setScreen(new SelectWorldScreen(this));
    }

    @Override public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (overlayTitle != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                overlayTitle = null;
                overlayBody = null;
            }
            return true;
        }
        if(key==GLFW.GLFW_KEY_LEFT){selected=Math.floorMod(selected-1,GAMES.length);return true;}
        if(key==GLFW.GLFW_KEY_RIGHT){selected=Math.floorMod(selected+1,GAMES.length);return true;}
        if(key==GLFW.GLFW_KEY_ENTER||key==GLFW.GLFW_KEY_KP_ENTER){openSelected();return true;}
        if(key==GLFW.GLFW_KEY_ESCAPE) {
            if (overlayTitle != null) { overlayTitle = null; overlayBody = null; }
            return true;
        }
        return super.keyPressed(event);
    }

    @Override public boolean shouldCloseOnEsc(){return false;}
}
