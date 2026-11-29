"""Captura o relatório HTML original produzido pelo Postman CLI."""
from pathlib import Path
from shutil import which
from playwright.sync_api import sync_playwright

destino = Path("capturas")
destino.mkdir(exist_ok=True)
with sync_playwright() as engine:
    browser = engine.chromium.launch(executable_path=which("google-chrome"))
    page = browser.new_page(viewport={"width": 1080, "height": 840})
    page.goto(Path("resultado.html").resolve().as_uri())
    page.screenshot(path=destino / "00-full.jpg", type="jpeg", quality=80)
    from PIL import Image
    resumo = Image.open(destino / "00-full.jpg")
    resumo.crop((0, 0, 1080, 715)).save(destino / "00.jpg", quality=85)
    (destino / "00-full.jpg").unlink()
    page.get_by_text("All Requests", exact=True).click()
    nomes = page.locator(".execution-name").all_text_contents()
    assert len(nomes) == 13
    for indice, nome in enumerate(nomes, 1):
        titulo = page.locator(".execution-name").nth(indice - 1)
        titulo.scroll_into_view_if_needed()
        painel = titulo.locator("xpath=ancestor::div[contains(concat(' ',normalize-space(@class),' '),' dynamic-accordion ')][1]")
        titulo.click()
        status = painel.locator(".http").first.inner_text() if painel.locator(".http").count() else ""
        if indice == 1:
            painel.get_by_text("Response headers", exact=False).click()
        if status.startswith("204"):
            pass
        elif status.startswith("409"):
            painel.get_by_text("Response body", exact=True).click()
        else:
            for rotulo in ["Request body", "Response body"]:
                botao = painel.get_by_text(rotulo, exact=True)
                if botao.count():
                    botao.first.click()
        painel.screenshot(path=destino / f"{indice:02}.jpg", type="jpeg", quality=80)
        titulo.click()
    browser.close()
